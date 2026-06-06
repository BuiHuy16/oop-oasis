import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Week10 {
    
    /**
     * this is a comment.
     */
    List<String> getAllFunctions(String fileContent) {
        List<String> res = new ArrayList<>();
        fileContent = removeComments(fileContent);
        String packageName = extractPackage(fileContent);
        Map<String, String> imports = extractImports(fileContent);
        Set<String> localClasses = extractLocalClasses(fileContent);
        List<String[]> rawMethods = extractStaticMethods(fileContent, localClasses);
        for (String[] m : rawMethods) {
            String methodName = m[0];
            String paramList = m[1];
            String signature 
            = buildSignature(methodName, paramList, packageName, imports, localClasses);
            res.add(signature);
        }
        return res;
    }

    /**
     * this is a comment.
     */
    private String removeComments(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        StringBuilder out = new StringBuilder(s.length());
        boolean inSingleLineComment = false;
        boolean inMultiLineComment = false;
        boolean inString = false;   
        boolean inChar = false;     
        boolean escape = false;     
        int len = s.length();
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            char next = (i + 1 < len) ? s.charAt(i + 1) : '\0';
            if (inSingleLineComment) {
                if (c == '\n') {
                    inSingleLineComment = false;
                    out.append(c); 
                }
                continue;
            }
            if (inMultiLineComment) {
                if (c == '*' && next == '/') {
                    inMultiLineComment = false;
                    i++;
                }
                continue;
            }
            if (inString) {
                out.append(c);
                if (escape) {
                    escape = false;
                } else {
                    if (c == '\\') {
                        escape = true;
                    } else if (c == '"') {
                        inString = false;
                    }
                }
                continue;
            }
            if (inChar) {
                out.append(c);
                if (escape) {
                    escape = false;
                } else {
                    if (c == '\\') {
                        escape = true;
                    } else if (c == '\'') {
                        inChar = false;
                    }
                }
                continue;
            }
            if (c == '/' && next == '/') {
                inSingleLineComment = true;
                i++; 
                continue;
            } else if (c == '/' && next == '*') {
                inMultiLineComment = true;
                i++;
                continue;
            } else if (c == '"') {
                inString = true;
                out.append(c);
                continue;
            } else if (c == '\'') {
                inChar = true;
                out.append(c);
                continue;
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }

    /**
     * this is a comment.
     */
    private String extractPackage(String s) {
        int idx = s.indexOf("package");
        if (idx == -1) {
            return "";
        }

        // Cắt từ "package" đến hết dòng
        int start = idx + "package".length();
        int end = s.indexOf(";", start);
        if (end == -1) {
            return "";
        }
        String pkg = s.substring(start, end).trim();
        return pkg;
    }

    /**
     * this is a comment.
     */
    private Map<String, String> extractImports(String s) {
        Map<String, String> imports = new HashMap<>();

        // tách nội dung theo dòng
        String[] lines = s.split("\\r?\\n");
        for (String line : lines) {
            line = line.trim();

            // chỉ xử lý dòng bắt đầu bằng "import"
            if (!line.startsWith("import ")) {
                continue;
            }

            // bỏ qua import static
            if (line.startsWith("import static")) {
                continue;
            }

            // tìm vị trí dấu ';'
            int semicolonIndex = line.indexOf(';');
            if (semicolonIndex == -1) {
                continue;
            }

            // cắt chuỗi giữa "import" và ";"
            String imp = line.substring("import".length(), semicolonIndex).trim();

            // bỏ qua import kiểu wildcard (*)
            if (imp.endsWith(".*")) {
                continue;
            }

            // lấy class name ngắn nhất
            int lastDot = imp.lastIndexOf('.');
            if (lastDot == -1 || lastDot == imp.length() - 1) {
                continue;
            }
            String shortName = imp.substring(lastDot + 1);
            imports.put(shortName, imp);
        }
        return imports;
    }

    /**
     * this is a comment.
     */
    private Set<String> extractLocalClasses(String s) {
        Set<String> classes = new HashSet<>();

        // tách theo dòng
        String[] lines = s.split("\\r?\\n");
        for (String line : lines) {
            line = line.trim();

            // bỏ qua dòng trống hoặc không có "class"/"interface"
            if (line.isEmpty()) {
                continue;
            }
            if (!line.contains("class ") && !line.contains("interface ")) {
                continue;
            }

            // tìm vị trí từ khóa class hoặc interface
            int idx = line.indexOf("class ");
            boolean isInterface = false;
            if (idx == -1) {
                idx = line.indexOf("interface ");
                isInterface = true;
            }
            if (idx == -1) {
                continue;
            }

            // lấy phần sau từ khóa class/interface
            String after = line.substring(idx + (isInterface ? 10 : 6)).trim();
            if (after.isEmpty()) {
                continue;
            }

            // class name là từ đầu tiên đến khi gặp khoảng trắng, {, hoặc extends, implements
            String name = after.split("[\\s\\{]")[0].trim();
            if (!name.isEmpty()) {
                classes.add(name);
            }
        }
        return classes;
    }

    /**
     * this is a comment.
     */
    private List<String[]> extractStaticMethods(String s, Set<String> localClasses) {
        List<String[]> methods = new ArrayList<>();
        // loại bỏ xuống dòng dư, gom về một dòng để dễ quét
        s = s.replace("\r", " ");
        s = s.replace("\n", " ");
        int idx = 0;
        while ((idx = s.indexOf("static", idx)) != -1) {
            // kiểm tra có phải static method không
            String afterStatic = s.substring(idx + 6).trim();
            // bỏ qua nếu là field, class, enum, interface, final
            if (afterStatic.startsWith("final")
                || afterStatic.startsWith("class")
                || afterStatic.startsWith("enum")
                || afterStatic.startsWith("interface")) {
                idx += 6;
                continue;
            }
            if (!afterStatic.matches(".*\\)\\s*\\{.*")) {
                idx += 6;
                continue;
            }
            int openParen = s.indexOf('(', idx);
            if (openParen == -1) {
                break;
            }
            int closeParen = findMatchingParen(s, openParen);
            if (closeParen == -1) {
                break;
            }
            // kiểm tra xem đây có phải khai báo biến static không
            int eqIndex = s.indexOf('=', idx);
            if (eqIndex != -1 && eqIndex < openParen) {
                // Có dấu '=' trước '(' thì không phải method
                idx = openParen + 1;
                continue;
            }
            String before = s.substring(0, openParen).trim();
            String[] tokens = before.split("\\s+");
            if (tokens.length == 0) {
                idx = openParen + 1;
                continue;
            }
            String methodName = tokens[tokens.length - 1];
            // bỏ qua constructor
            if (localClasses.contains(methodName)) {
                idx = openParen + 1;
                continue;
            }
            if (!isValidIdentifier(methodName)) {
                idx = openParen + 1;
                continue;
            }
            String paramList = s.substring(openParen + 1, closeParen).trim();
            methods.add(new String[]{methodName, paramList});
            idx = closeParen + 1;
        }
        return methods;
    }

    /**
     * this is a comment.
     */
    private String buildSignature(String name, String params, String pkg,
                            Map<String, String> imports, Set<String> locals) {
        params = params.trim();
        if (params.isEmpty()) {
            return name + "()";
        }
        // Tách tham số đúng với nested generics
        List<String> paramList = new ArrayList<>();
        int depth = 0;
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < params.length(); i++) {
            char c = params.charAt(i);
            if (c == '<') {
                depth++;
            }
            if (c == '>') {
                depth--;
            }
            if (c == ',' && depth == 0) {
                paramList.add(current.toString().trim());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        if (current.length() > 0) {
            paramList.add(current.toString().trim());
        }
        List<String> finalTypes = new ArrayList<>();
        for (String p : paramList) {
            // Bỏ annotation nếu có
            while (p.startsWith("@")) {
                int spaceIdx = p.indexOf(' ');
                if (spaceIdx == -1) {
                    break;
                }
                p = p.substring(spaceIdx + 1).trim();
            }
            // tách type (lấy tất cả trừ token cuối nếu có tên biến)
            String[] tokens = p.split("\\s+");
            String type;
            if (tokens.length == 1) {
                type = tokens[0]; // chỉ có type, không có tên biến
            } else {
                type = String.join(" ", java.util.Arrays.copyOf(tokens, tokens.length - 1));
            }
            type = type.replace("...", ""); // loại bỏ ... nếu có
            type = qualifyType(type, pkg, imports, locals);
            finalTypes.add(type);
        }
        return name + "(" + String.join(",", finalTypes) + ")";
    }

    /**
     * this is a comment.
     */
    private int findMatchingParen(String s, int openIndex) {
        int depth = 0;
        for (int i = openIndex; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                depth++;
            } else if (c == ')') {
                depth--;
                if (depth == 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    /**
     * this is a comment.
     */
    private boolean isValidIdentifier(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            return false;
        }
        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * this is a comment.
     */
    private String qualifyType(String type, String pkg, 
        Map<String, String> imports, Set<String> locals) {
        type = type.trim();
        if (isPrimitive(type)) {
            return type;
        }
        // Nếu là generic như Range<Integer>
        if (type.contains("<")) {
            int start = type.indexOf('<');
            int end = type.lastIndexOf('>');
            if (end > start) {
                String outer = type.substring(0, start);
                String inner = type.substring(start + 1, end);
                return qualifyType(outer, pkg, imports, locals)
                        + "<" + qualifyType(inner, pkg, imports, locals) + ">";
            }
        }

        // Nếu là mảng
        if (type.endsWith("[]")) {
            return qualifyType(type.substring(0, type.length() - 2), pkg, imports, locals) + "[]";
        }

        // Nếu là generic type parameter
        if (type.length() == 1 && Character.isUpperCase(type.charAt(0))) {
            return type;
        }

        // Nếu đã fully qualified
        if (type.contains(".")) {
            return type;
        }

        // Nếu có trong import
        if (imports.containsKey(type)) {
            return imports.get(type);
        }

        // Nếu thuộc java.lang
        try {
            Class.forName("java.lang." + type);
            return "java.lang." + type;
        } catch (ClassNotFoundException e) {
            // không phải java.lang
        }

        // Nếu là class trong cùng file
        if (locals.contains(type)) {
            return pkg + "." + type;
        }

        // Còn lại: giữ nguyên
        return type;
    }

    /**
     * this is a comment.
     */
    private boolean isPrimitive(String t) {
        return t.equals("int") 
        || t.equals("long") 
        || t.equals("double") 
        || t.equals("float") 
        || t.equals("short") 
        || t.equals("byte") 
        || t.equals("boolean") 
        || t.equals("char") 
        || t.equals("void");
    }
}
