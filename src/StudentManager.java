import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null) {
            System.out.println("Error: student cannot be null");
            return;
        }
        students.add(student);
        System.out.println("Added: " + student);
    }

    public Student findByName(String name) {
        if (name == null || name.isEmpty()) {
            return null;
        }
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteByName(String name) {
        Student found = findByName(name);
        if (found != null) {
            students.remove(found);
            System.out.println("Deleted: " + found);
            return true;
        }
        System.out.println("Student not found: " + name);
        return false;
    }

    public int getCount() {
        return students.size();
    }

    public void listAll() {
        System.out.println("=== All Students (Total: " + students.size() + ") ===");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student("001", "Alice", 20, 3.8));
        manager.addStudent(new Student("002", "Bob", 21, 3.5));
        manager.addStudent(new Student("003", "Charlie", 19, 3.9));
        manager.listAll();
        manager.deleteByName("Bob");
        manager.listAll();
    }
}
