import java.util.*;
import java.util.stream.*;
 
public class StudentRecordsSystem {
 
    record Student(int id, String name, String dept, double gpa, List<String> courses) {
        @Override public String toString() {
            return String.format("[%03d] %-15s %-5s GPA:%.1f  Courses:%s", id, name, dept, gpa, courses);
        }
    }
 
    private final Map<Integer, Student>          byId     = new HashMap<>();
    private final Map<String, Set<Student>>      byDept   = new HashMap<>();
    private final TreeMap<Double, List<Student>> byGpa    = new TreeMap<>(Comparator.reverseOrder());
    private final PriorityQueue<Student>         topQueue =
        new PriorityQueue<>(Comparator.comparingDouble(Student::gpa).reversed());
 
    public void enrol(Student s) {
        byId.put(s.id(), s);
        byDept.computeIfAbsent(s.dept(), k -> new LinkedHashSet<>()).add(s);
        byGpa.computeIfAbsent(s.gpa(), k -> new ArrayList<>()).add(s);
        topQueue.offer(s);
    }
 
    public boolean withdraw(int id) {
        Student s = byId.remove(id);
        if (s == null) return false;
        byDept.getOrDefault(s.dept(), Set.of()).remove(s);
        List<Student> gpaList = byGpa.get(s.gpa());
        if (gpaList != null) {
            gpaList.remove(s);
            if (gpaList.isEmpty()) byGpa.remove(s.gpa());
        }
        topQueue.remove(s);
        return true;
    }
 
    public Optional<Student> findById(int id) { return Optional.ofNullable(byId.get(id)); }
 
    public List<Student> getDeptRoster(String dept) {
        return byDept.getOrDefault(dept, Set.of()).stream()
            .sorted(Comparator.comparingDouble(Student::gpa).reversed())
            .collect(Collectors.toList());
    }
 
    public List<Student> getTopN(int n) {
        return byId.values().stream()
            .sorted(Comparator.comparingDouble(Student::gpa).reversed())
            .limit(n).collect(Collectors.toList());
    }
 
    public List<Student> searchByName(String query) {
        String q = query.toLowerCase();
        return byId.values().stream()
            .filter(s -> s.name().toLowerCase().contains(q))
            .collect(Collectors.toList());
    }
 
    public void printFullReport() {
        System.out.println("\n" + "=".repeat(65));
        System.out.println("             STUDENT RECORDS FULL REPORT");
        System.out.println("=".repeat(65));
        System.out.println("Total enrolled: " + byId.size());
        if (!topQueue.isEmpty())
            System.out.println("Top student:    " + topQueue.peek().name() + " (GPA: " + topQueue.peek().gpa() + ")");
 
        System.out.println("\nDEPARTMENT SUMMARY:");
        System.out.println("-".repeat(65));
        System.out.printf("  %-8s  %-6s  %-8s  %-15s%n","Dept","Count","Avg GPA","Top Student");
        byDept.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(e -> {
            var list = e.getValue();
            double avg = list.stream().mapToDouble(Student::gpa).average().orElse(0);
            String top = list.stream().max(Comparator.comparingDouble(Student::gpa)).map(Student::name).orElse("N/A");
            System.out.printf("  %-8s  %-6d  %-8.2f  %-15s%n", e.getKey(), list.size(), avg, top);
        });
 
        System.out.println("\nTOP 5 STUDENTS (by GPA):");
        System.out.println("-".repeat(65));
        int[] rank = {1};
        getTopN(5).forEach(s -> System.out.printf("  #%d  %s%n", rank[0]++, s));
    }
 
    public static void main(String[] args) {
        var sys = new StudentRecordsSystem();
        sys.enrol(new Student(101,"Arjun",   "CS",  9.2, List.of("Algo","OOP","DB")));
        sys.enrol(new Student(102,"Priya",   "CS",  8.8, List.of("Algo","ML")));
        sys.enrol(new Student(103,"Rahul",   "IT",  7.5, List.of("Web","DB")));
        sys.enrol(new Student(104,"Meera",   "CS",  9.5, List.of("Algo","Research")));
        sys.enrol(new Student(105,"Kiran",   "IT",  8.2, List.of("Cloud","Security")));
        sys.enrol(new Student(106,"Divya",   "ECE", 7.9, List.of("VLSI","Embedded")));
        sys.enrol(new Student(107,"Vikram",  "ECE", 8.6, List.of("Signal","Comm")));
        sys.enrol(new Student(108,"Sneha",   "IT",  9.1, List.of("AI","Security")));
        sys.enrol(new Student(109,"Aditya",  "CS",  7.8, List.of("OOP","DB")));
        sys.enrol(new Student(110,"Lakshmi", "ECE", 8.4, List.of("Embedded","IoT")));
        sys.printFullReport();
        System.out.println("\nCS Dept roster:");
        sys.getDeptRoster("CS").forEach(s -> System.out.println("  " + s));
        System.out.println("\nSearch 'ar':");
        sys.searchByName("ar").forEach(s -> System.out.println("  " + s));
        sys.withdraw(102);
        System.out.println("\nAfter withdrawing Priya (102):");
        sys.printFullReport();
    }
}
