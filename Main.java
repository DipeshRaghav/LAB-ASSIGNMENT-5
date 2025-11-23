import java.util.*;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StudentManager mgr = new StudentManager();
        String file = "students.txt";
        try { mgr.load(file); } catch(Exception e) { /* ignore if missing */ }
        boolean running = true;
        while (running) {
            System.out.println("===== Capstone Student Menu =====");
            System.out.println("1. Add Student\n2. View All Students\n3. Search by Roll\n4. Delete by Roll\n5. Sort by Marks\n6. Save and Exit");
            System.out.print("Enter choice: "); int ch = Integer.parseInt(sc.nextLine());
            switch(ch) {
                case 1:
                    System.out.print("Enter Roll No: "); int roll = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: "); String name = sc.nextLine();
                    System.out.print("Enter Email: "); String email = sc.nextLine();
                    System.out.print("Enter Course: "); String course = sc.nextLine();
                    System.out.print("Enter Marks: "); double marks = Double.parseDouble(sc.nextLine());
                    Student s = new Student(roll,name,email,course,marks);
                    try { mgr.simulateLoading(); mgr.addStudent(s); System.out.println("Added."); } catch(Exception e){ System.out.println("Error: " + e.getMessage()); }
                    break;
                case 2:
                    for (Student st: mgr.viewAllStudents()) st.displayInfo();
                    break;
                case 3:
                    System.out.print("Enter roll to search: "); int r = Integer.parseInt(sc.nextLine());
                    Student found = mgr.searchStudent(r);
                    if (found==null) System.out.println("Not found"); else found.displayInfo();
                    break;
                case 4:
                    System.out.print("Enter roll to delete: "); int d = Integer.parseInt(sc.nextLine());
                    if (mgr.deleteStudent(d)) System.out.println("Deleted"); else System.out.println("Not found");
                    break;
                case 5:
                    List<Student> all = mgr.viewAllStudents();
                    all.sort(Comparator.comparingDouble(st -> -st.marks));
                    for (Student st: all) st.displayInfo();
                    break;
                case 6:
                    mgr.save(file);
                    System.out.println("Saved and exiting.");
                    running = false;
                    break;
                default: System.out.println("Invalid"); 
            }
        }
        sc.close();
    }
}
