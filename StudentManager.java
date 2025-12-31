import java.util.*;

public class StudentManager {
    private Map<Integer, Student> students = new HashMap<>();

    // Add Student
    public void addStudent(Student s) throws Exception {
        if (students.containsKey(s.getId())) {
            throw new Exception("Student with this ID already exists!");
        }
        students.put(s.getId(), s);
    }

    // Update Student
    public void updateStudent(int id, String name, String course) throws Exception {
        Student s = students.get(id);
        if (s == null) {
            throw new Exception("Student not found!");
        }
        s.setName(name);
        s.setCourse(course);
    }

    // Delete Student
    public void deleteStudent(int id) throws Exception {
        if (!students.containsKey(id)) {
            throw new Exception("Student not found!");
        }
        students.remove(id);
    }

    // Get All Students
    public Collection<Student> getAllStudents() {
        return students.values();
    }
}
