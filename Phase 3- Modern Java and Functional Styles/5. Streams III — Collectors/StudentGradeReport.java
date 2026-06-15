import java.util.*;
import java.util.stream.*;
 
public class StudentGradeReport {
    record Student(String name, int roll, double gpa, String dept) {
        String grade() {
            if (gpa >= 9) return "A";
            if (gpa >= 8) return "B";
            if (gpa >= 7) return "C";
            if (gpa >= 6) return "D";
            return "F";
        }
    }
 
    public static void main(String[] args) {
        var students = List.of(
            new Student("Ali",  101, 9.2, "CS"),
            new Student("Anu",  102, 8.5, "CS"),
            new Student("Sandy",  103, 7.3, "CS"),
            new Student("Meera",  104, 9.5, "CS"),
            new Student("Chloe",  105, 6.8, "CS"),
            new Student("Rahul",  106, 9.1, "IT"),
            new Student("Lemon", 107, 7.9, "IT"),
            new Student("Kenan",108, 8.2, "IT"),
            new Student("Rajesh", 109, 5.5, "IT"),
            new Student("Ananya", 110, 8.9, "IT"),
            new Student("Vikram", 111, 7.1, "ECE"),
            new Student("Deepa",  112, 9.3, "ECE"),
            new Student("Harish", 113, 6.4, "ECE"),
            new Student("Pooja",  114, 8.7, "ECE"),
            new Student("Sandeep",115, 5.9, "ECE")
        );
 
        var byDept = students.stream().collect(Collectors.groupingBy(Student::dept));
        System.out.println("\n1. By Department:");
        byDept.forEach((dept, list) ->System.out.println("  " + dept + ": " + list.stream().map(Student::name).collect(Collectors.joining(", "))));
 
        var countByDept = students.stream().collect(Collectors.groupingBy(Student::dept, Collectors.counting()));
        System.out.println("\n2. Count: " + countByDept);
 
        var avgGpaByDept = students.stream().collect(Collectors.groupingBy(Student::dept, Collectors.averagingDouble(Student::gpa)));
        System.out.println("\n3. Average GPA:");
        avgGpaByDept.forEach((dept, avg) -> System.out.printf("  %s: %.2f%n", dept, avg));
 
        var byGrade = students.stream().collect(Collectors.groupingBy(Student::grade, Collectors.mapping(Student::name, Collectors.toList())));
        System.out.println("\n4. By Grade: " + byGrade);
 
        System.out.println("\n5. Names per Dept:");
        students.stream().collect(Collectors.groupingBy(Student::dept,Collectors.mapping(Student::name, Collectors.joining(", ")))).forEach((dept, names) -> System.out.println("  " + dept + ": " + names));
 
        var passFailMap = students.stream().collect(Collectors.partitioningBy(s -> s.gpa() >= 6.0));
        System.out.println("\n6. Passed: " + passFailMap.get(true).size() + ", Failed: " + passFailMap.get(false).size());
 
        var stats = students.stream().collect(Collectors.summarizingDouble(Student::gpa));
        System.out.printf("\n7. GPA Stats — Count:%d, Min:%.1f, Max:%.1f, Avg:%.2f%n",
            (long)stats.getCount(), stats.getMin(), stats.getMax(), stats.getAverage());
 
        var nested = students.stream().collect(Collectors.groupingBy(Student::dept, Collectors.groupingBy(Student::grade, Collectors.counting())));
        System.out.println("\n8. Nested (Dept > Grade > Count):");
        nested.forEach((dept, gradeMap) -> { System.out.println("  " + dept); gradeMap.forEach((g, c) -> System.out.println("    Grade " + g + ": " + c)); });
    }
}