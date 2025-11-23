import java.util.*;
import java.io.*;
public class StudentManager implements RecordActions {
    private Map<Integer, Student> map = new HashMap<>();
    public void load(String path) throws IOException {
        List<String> lines = FileUtil.readLines(path);
        for (String l: lines) {
            String[] p = l.split(",", -1);
            if (p.length>=5) map.put(Integer.parseInt(p[0]), new Student(Integer.parseInt(p[0]), p[1], p[2], p[3], Double.parseDouble(p[4])));
        }
    }
    public void save(String path) throws IOException {
        List<String> out = new ArrayList<>();
        for (Student s: map.values()) out.add(s.getRollNo() + "," + s.getName() + "," + s.email + "," + s.course + "," + s.marks);
        FileUtil.writeLines(path, out);
    }
    @Override public void addStudent(Student s){ if (map.containsKey(s.getRollNo())) throw new IllegalArgumentException("Duplicate roll"); map.put(s.getRollNo(), s); }
    @Override public boolean deleteStudent(int rollNo){ return map.remove(rollNo)!=null; }
    @Override public boolean updateStudent(int rollNo, Student updated){ if (!map.containsKey(rollNo)) return false; map.put(rollNo, updated); return true; }
    @Override public Student searchStudent(int rollNo){ return map.get(rollNo); }
    @Override public List<Student> viewAllStudents(){ return new ArrayList<>(map.values()); }
    public void simulateLoading(){ Thread t = new Thread(new Loader("Simulating")); t.start(); try{ t.join(); } catch(InterruptedException e){ Thread.currentThread().interrupt(); } }
}
