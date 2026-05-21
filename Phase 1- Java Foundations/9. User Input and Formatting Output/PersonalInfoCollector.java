import java.util.Scanner;
public class PersonalInfoCollector{
    public static void main(String[] args) {
       var sc=new Scanner(System.in);
       System.out.println("full name: ");
       var name=sc.nextLine();
       System.out.println("age: ");
       var age=sc.nextInt();
       System.out.println("height in metres: ");
       var height=sc.nextDouble();
       System.out.println("are you a student?(true/false): ");
       var isStudent=sc.nextBoolean();
       System.out.println();
       System.out.println("  Personal Information  ");
       System.out.println();
       System.out.printf("%-10s: %s%n", "Name", name);
       System.out.printf("%-10s: %d%n", "Age", age);
       System.out.printf("%-10s: %.2f%n", "Height", height);
       System.out.printf("%-10s: %b%n", "Student", isStudent);
}}