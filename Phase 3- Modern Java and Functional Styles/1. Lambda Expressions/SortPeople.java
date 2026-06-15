import java.util.*;
 
public class SortPeople {
    record Person(String name, int age, double salary, String city) {}
 
    static void printPeople(Person[] people, String label) {
        System.out.println("\n--- " + label + " ---");
        for (var p : people)
            System.out.printf("  %-12s | Age: %2d | Salary: %8.0f | %s%n",p.name(), p.age(), p.salary(), p.city());
    }
 
    public static void main(String[] args) {
        Person[] people = {
            new Person("Anu",  28, 75000, "Kolkata"),
            new Person("Ali",  22, 55000, "Delhi"),
            new Person("Sandy",   35, 95000, "Chennai"),
            new Person("Abhi",  22, 60000, "Pune"),
            new Person("Kenen",  28, 82000, "Bengaluru"),
            new Person("Clementine",   31, 72000, "Mumbai"),
        };
 
        Arrays.sort(people, Comparator.comparing(Person::name));
        printPeople(people, "1. Name alphabetically A-Z");
 
        Arrays.sort(people, Comparator.comparingInt(Person::age).reversed());
        printPeople(people, "2. Age descending");
 
        Arrays.sort(people, Comparator.comparingDouble(Person::salary).reversed().thenComparing(Person::name));
        printPeople(people, "3. Salary descending, Name ascending");
 
        Arrays.sort(people, Comparator.comparing(Person::city).thenComparingInt(Person::age));
        printPeople(people, "4. City ascending, Age ascending");
 
        Arrays.sort(people, (a, b) -> Integer.compare(a.name().length(), b.name().length()));
        printPeople(people, "5. Name length ascending");
    }
}
