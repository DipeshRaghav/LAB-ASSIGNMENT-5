import java.util.*;
public interface RecordActions {
    void addStudent(Student s);
    boolean deleteStudent(int rollNo);
    boolean updateStudent(int rollNo, Student updated);
    Student searchStudent(int rollNo);
    List<Student> viewAllStudents();
}
