import java.util.*;
import java.util.function.*;
 
public class StudentReport {
    record Student(String name, int roll, double gpa, String dept) {}

    static void printStudentName(Student s) {
    System.out.println(s.name());
    }
    public static void main(String[] args) {
        Consumer<Student> printName = StudentReport::printStudentName;
        Function<Student, String> getName = Student::name;
        Function<Student, Double> getGpa = Student::gpa;
        Predicate<Student> highGpa = s -> s.gpa() >= 9.0; 
        Comparator<Student> byDeptThenGpaDesc =Comparator.comparing(Student::dept).thenComparing(Comparator.comparing(Student::gpa).reversed());
 
        Student[] students = {
            new Student("Ali",  101, 9.2, "CSE"),
            new Student("Anu",  102, 8.5, "ME"),
            new Student("Hari",  103, 9.5, "ECE"),
            new Student("Kenen",  104, 8.8, "EEE"),
            new Student("Amir",  105, 7.9, "CE"),
            new Student("Naoko",  106, 9.1, "CSE"),
        };
            Arrays.sort(students, byDeptThenGpaDesc);
        System.out.println("Sorted students:");
        for (var s : students) printName.accept(s);
 
        System.out.println("\nStudents withGPA >= 9.0:");
        for (var s : students)
            if (highGpa.test(s)) System.out.printf("  %s: %.1f%n", getName.apply(s), getGpa.apply(s));
     
    }
}
