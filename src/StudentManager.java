import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Added: " + student);
    }

    public Student findByName(String name) {
        for (Student s : students) {
            if (s.getName().equals(name)) {
                return s;
            }
        }
        return null;
    }

    public void listAll() {
        System.out.println("=== All Students ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student("001", "Alice", 20, 3.8));
        manager.addStudent(new Student("002", "Bob", 21, 3.5));
        manager.listAll();
    }
}
