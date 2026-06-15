import java.util.*;

public class EmployeeAnalysis {
    static record Employee(String name, String dept, double salary, int yearsOfExperience) {}
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Ali", "Engineering", 85000, 8),
                new Employee("Anu", "Engineering", 95000, 12),
                new Employee("Sandy", "Marketing", 70000, 4),
                new Employee("David", "Marketing", 90000, 11),
                new Employee("Emma", "HR", 50000, 6),
                new Employee("Anne", "HR", 45000, 3),
                new Employee("Bush", "Finance", 80000, 9),
                new Employee("Henry", "Finance", 60000, 2),
                new Employee("Mike", "Engineering", 75000, 5),
                new Employee("Steve", "Marketing", 65000, 7)
        );

        double totalPayroll = employees.stream().mapToDouble(Employee::salary).sum();
        System.out.println("1. Total Payroll: " + totalPayroll);

        double avgEngineeringSalary = employees.stream().filter(e -> e.dept().equals("Engineering")).mapToDouble(Employee::salary).average().orElse(0);
        System.out.println("2. Average Engineering Salary: " + avgEngineeringSalary);

        employees.stream().max(Comparator.comparingDouble(Employee::salary)).ifPresent(e -> System.out.println("3. Highest Paid Employee: " + e.name() + " - " + e.salary()));

        boolean allAbove40000 = employees.stream().allMatch(e -> e.salary() >= 40000);
        System.out.println("4. All employees earn at least 40000? " + allAbove40000);

        boolean marketingAbove80000 = employees.stream().anyMatch(e -> e.dept().equals("Marketing") && e.salary() > 80000);
        System.out.println("5. Any Marketing employee earns above 80000? " + marketingAbove80000);

        employees.stream().filter(e -> e.yearsOfExperience() >= 10).findFirst().ifPresent(e -> System.out.println("6. First Employee with 10+ Years Experience: " + e));

        double experiencedPayroll = employees.stream().filter(e -> e.yearsOfExperience() >= 5).mapToDouble(Employee::salary).sum();
        System.out.println("7. Total Salary of Employees with 5+ Years Experience: " + experiencedPayroll);

        long departmentCount = employees.stream().map(Employee::dept).distinct().count();
        System.out.println("8. Number of Departments: " + departmentCount);
    }
}