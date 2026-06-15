import java.util.*;
import java.util.stream.*;
 
public class CourseEnrollmentSystem {
    record CourseModule(String title, List<String> topics) {}
    record Course(String name, String category, List<CourseModule> modules) {}
 
    public static void main(String[] args) {
        var courses = List.of(
            new Course("Core Java", "Programming", List.of(
                new CourseModule("Basics",    List.of("Variables", "Loops", "Methods", "Arrays")),
                new CourseModule("OOP",       List.of("Classes", "Inheritance", "Interfaces", "Generics")),
                new CourseModule("Functional",List.of("Lambdas", "Streams", "Optional")))),
            new Course("Python Basics", "Programming", List.of(
                new CourseModule("Intro",     List.of("Variables", "Loops", "Functions")),
                new CourseModule("OOP",       List.of("Classes", "Inheritance", "Modules")))),
            new Course("Data Analysis", "Data Science", List.of(
                new CourseModule("Pandas",    List.of("DataFrames", "Filtering", "GroupBy")),
                new CourseModule("Visualise", List.of("Matplotlib", "Seaborn", "Plotly")))),
            new Course("Machine Learning", "Data Science", List.of(
                new CourseModule("Regression",List.of("Linear", "Logistic", "Evaluation")),
                new CourseModule("Trees",     List.of("Decision Trees", "Random Forest", "Boosting"))))
        );
 
        var allTopics = courses.stream().flatMap(c -> c.modules().stream()).flatMap(m -> m.topics().stream()).distinct().sorted().toList();
        System.out.println("\n1. Unique topics (" + allTopics.size() + "): " + allTopics);
 
        var progTopics = courses.stream().filter(c -> c.category().equals("Programming")).flatMap(c -> c.modules().stream()).flatMap(m -> m.topics().stream()).distinct().sorted().toList();
        System.out.println("\n2. Programming topics: " + progTopics);
 
        String searchTopic = "Generics";
        var covering = courses.stream().filter(c -> c.modules().stream().flatMap(m -> m.topics().stream()).anyMatch(t -> t.equals(searchTopic))).map(Course::name).toList();
        System.out.println("\n3. Courses with '" + searchTopic + "': " + covering);
 
        long totalTopics = courses.stream().flatMap(c -> c.modules().stream()).flatMap(m -> m.topics().stream()).count();
        System.out.println("\n4. Total topics: " + totalTopics);
 
        courses.stream().flatMap(c -> c.modules().stream()).flatMap(m -> m.topics().stream()).collect(Collectors.groupingBy(t -> t, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(e -> System.out.println("\n5. Most common: '" + e.getKey() + "' (" + e.getValue() + "x)"));
 
        System.out.println("\n\n6. Course-Topic pairs: ");
        courses.stream().flatMap(c -> c.modules().stream().flatMap(m -> m.topics().stream()).map(t -> c.name() + " -> " + t)).forEach(pair -> System.out.println("   " + pair));
    }
}
