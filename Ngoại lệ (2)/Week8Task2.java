import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Week8Task2 {
    
    /**
     * no idea.
     */
    public void nullPointerEx() {
        String s = null;
        System.out.println(s.length());
    }

    /**
     * no idea.
     */
    public String nullPointerExTest() {
        try {
            nullPointerEx();
            return "No error.";
        } catch (NullPointerException e) {
                return "Lỗi Null Pointer";
        }
    }

    /**
     * no idea.
     */
    public void arrayIndexOutOfBoundsEx() {
        int[] arr = new int[5];
        System.out.println(arr[5]);
    }

    /**
     * no idea.
     */
    public String arrayIndexOutOfBoundsExTest() {
        try {
            arrayIndexOutOfBoundsEx();
            return "No error.";
        } catch (ArrayIndexOutOfBoundsException e) {
                return "Lỗi Array Index Out of Bounds";
        }
    }

    /**
     * no idea.
     */
    public void arithmeticEx() {
        int a = 5;
        int b = 0;
        System.out.println(a / b);
    }

    /**
     * no idea.
     */
    public String arithmeticExTest() {
        try {
            arithmeticEx();
            return "No error.";
        } catch (ArithmeticException e) {
                return "Lỗi Arithmetic";
        }
    }

    /**
     * no idea.
     */
    public void fileNotFoundEx() throws FileNotFoundException {
        File file = new File("hello.txt");
        Scanner scanner = new Scanner(file);
    }

    /**
     * no idea.
     */
    public String fileNotFoundExTest() {
        try {
            fileNotFoundEx();
            return "No error.";
        } catch (FileNotFoundException e) {
            return "Lỗi File Not Found";
        }
    }

    /**
     * no idea.
     */
    public void ioEx() throws IOException {
        FileReader reader = new FileReader("hello.txt");
        reader.read();
        reader.close();
    }

    /**
     * no idea.
     */
    public String ioExTest() {
        try {
            ioEx();
            return "No error.";
        } catch (IOException e) {
            return "Lỗi IO";
        }
    }
}