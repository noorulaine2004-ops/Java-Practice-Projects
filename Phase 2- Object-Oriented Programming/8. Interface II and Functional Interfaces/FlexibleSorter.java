import java.util.*;
public class FlexibleSorter{
    static void sortAndPrint(Student[] students, Comparator<Student> comp){
       Arrays.sort(students,comp);
       for(Student s:students)
        System.out.println(s);
    }
    public static void main(String[] args) {
        Student[] students = {
                new Student("Ali", 8.5),
                new Student("Zayn", 9.2),
                new Student("Taylor", 8.5),
                new Student("Charlie", 7.9)
            };
        System.out.println("Sorting name alphabetically");
        sortAndPrint(students,Comparator.comparing(Student::getName));
        System.out.println("\n");
        System.out.println("Sorting gpa in descending order");
        sortAndPrint(students,Comparator.comparing(Student::getGpa).reversed());
        System.out.println("\n");
        System.out.println("Sorting gpa in descending order and name in ascending order");
        sortAndPrint(students,Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getName));
        System.out.println("\n");
    }
}
class Student {
    String name;
    double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }
    public String getName() {
        return name;
    }
    public double getGpa() {
        return gpa;
    }
    public String toString() {
        return name + " - GPA: " + gpa;
    }
}
