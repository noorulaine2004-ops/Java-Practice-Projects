import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentRoster {

    // Record
    record Student(String name, int roll, double gpa, String dept) {}

    // StudentRoster class
    static class Roster {
        private ArrayList<Student> roster = new ArrayList<>();

        // Add student
        public void enrol(Student s) {
            roster.add(s);
        }

        // Remove by name
        public boolean withdraw(String name) {
            for (Student s : roster) {
                if (s.name().equalsIgnoreCase(name)) {
                    roster.remove(s);
                    return true;
                }
            }
            return false;
        }

        // Find by roll number
        public Student findByRoll(int roll) {
            for (Student s : roster) {
                if (s.roll() == roll) {
                    return s;
                }
            }
            return null;
        }

        // Add GPA bonus
        public void promoteAll(double gpaBonus) {
            roster.replaceAll(s ->
                new Student(
                    s.name(),
                    s.roll(),
                    s.gpa() + gpaBonus,
                    s.dept()
                )
            );
        }

        // Sort by GPA (descending)
        public void sortByGpa() {
            roster.sort(
                Comparator.comparingDouble(Student::gpa).reversed()
            );
        }

        // Get students by department
        public List<Student> getDeptStudents(String dept) {
            ArrayList<Student> deptList = new ArrayList<>();

            for (Student s : roster) {
                if (s.dept().equalsIgnoreCase(dept)) {
                    deptList.add(s);
                }
            }

            return deptList;
        }

        // Print roster
        public void printRoster() {
            int i = 1;

            for (Student s : roster) {
                System.out.println(i + ". " + s);
                i++;
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        StudentRoster.Roster roster = new StudentRoster.Roster();

        // Enrol 8 students
        roster.enrol(new Student("Alice", 101, 8.9, "CSE"));
        roster.enrol(new Student("Bob", 102, 8.3, "ECE"));
        roster.enrol(new Student("Charlie", 103, 9.2, "CSE"));
        roster.enrol(new Student("David", 104, 7.8, "ME"));
        roster.enrol(new Student("Eva", 105, 8.7, "ECE"));
        roster.enrol(new Student("Frank", 106, 9.5, "CSE"));
        roster.enrol(new Student("Grace", 107, 7.9, "ME"));
        roster.enrol(new Student("Helen", 108, 8.4, "CSE"));

        System.out.println("Original Roster:");
        roster.printRoster();

        // Withdraw one student
        roster.withdraw("Bob");

        // Add GPA bonus
        roster.promoteAll(0.2);

        // Sort by GPA
        roster.sortByGpa();

        System.out.println("\nSorted Roster:");
        roster.printRoster();

        // Find student
        System.out.println("\nFind Roll 105:");
        System.out.println(roster.findByRoll(105));

        // Department students
        System.out.println("\nCSE Students:");
        List<Student> cse = roster.getDeptStudents("CSE");

        for (Student s : cse) {
            System.out.println(s);
        }
    }
}