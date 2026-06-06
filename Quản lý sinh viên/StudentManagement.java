public class StudentManagement {

    private Student[] students;
    private int cnt;

    /**
     * constructor mac dinh.
     */
    public StudentManagement() {
        students = new Student[100];
        cnt = 0;
    }

    /**
     * kiem tra cung lop.
     */
    public static boolean sameGroup(Student s1, Student s2) {
        return s1.getGroup().equals(s2.getGroup());
    }

    /**
     * them sinh vien.
     */
    public void addStudent(Student newStudent) {
        if (cnt < 100) {
            students[cnt] = newStudent;
            cnt++;
        }
    }
    
    /**
     * in danh sach theo lop.
     */
    public String studentsByGroup() {
        StringBuilder res = new StringBuilder();
        if (cnt == 0) {
            return null;
        }
        boolean[] duyet = new boolean[cnt];
        for (int i = 0; i < cnt; i++) {
            if (!duyet[i]) {
                String gr = students[i].getGroup();
                res.append(gr).append("\n");
            for (int j = i; j < cnt; j++) {
                if (students[j].getGroup().equals(gr)) {
                    res.append(students[j].getInfo()).append("\n");
                    duyet[j] = true;
                }
            }    
            }
        }
        return res.toString();
    }

    /**
     * xoa sinh vien.
     */
    public void removeStudent(String id) {
        for (int i = 0; i < cnt; i++) {
            if (students[i] != null) {
               if (students[i].getId().equals(id)) {
                    for (int j = i; j < cnt - 1; j++) {
                        students[j] = students[j + 1];
                    }
                    students[cnt - 1] = null;
                    cnt--;
                    break;
                } 
            }
        }
    }
}
