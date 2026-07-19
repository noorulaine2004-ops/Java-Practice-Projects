import java.util.*;

public class FactoryMethodsPractice {
    public static void main(String[] args) {

        // 1. Immutable list of 7 days of the week
        List<String> days = List.of(
                "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday", "Sunday"
        );

        System.out.println("1. Immutable List of Days");
        System.out.println("Size: " + days.size());
        System.out.println("Contains Friday? " + days.contains("Friday"));
        System.out.println("Elements: " + days);
        System.out.println();

        // 2. Mutable set starting with 5 programming languages
        Set<String> languages = new HashSet<>(Arrays.asList(
                "Java", "Python", "C", "C++", "Go"
        ));

        System.out.println("2. Mutable Set of Programming Languages");
        System.out.println("Size: " + languages.size());
        System.out.println("Contains Python? " + languages.contains("Python"));
        System.out.println("Elements:");
        for (String lang : languages) {
            System.out.println(lang);
        }
        System.out.println();

        // 3. Immutable map of 5 countries to their capital cities
        Map<String, String> capitals = Map.of(
                "India", "New Delhi",
                "USA", "Washington D.C.",
                "Japan", "Tokyo",
                "France", "Paris",
                "Australia", "Canberra"
        );

        System.out.println("3. Immutable Map of Countries and Capitals");
        System.out.println("Size: " + capitals.size());
        System.out.println("Contains India? " + capitals.containsKey("India"));
        System.out.println("Entries:");
        for (Map.Entry<String, String> entry : capitals.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();

        // 4. Mutable copy of the days list
        List<String> mutableDays = new ArrayList<>(days);
        mutableDays.add("Holiday");

        System.out.println("4. Mutable Copy of Days");
        System.out.println("Size: " + mutableDays.size());
        System.out.println("Contains Holiday? " + mutableDays.contains("Holiday"));
        System.out.println("Elements: " + mutableDays);
        System.out.println();

        // 5. Fully mutable list from array
        String[] langs = {"Java", "Python", "Go"};
        List<String> mutableLangs = new ArrayList<>(Arrays.asList(langs));
        mutableLangs.add("Rust");

        System.out.println("5. Fully Mutable List from Array");
        System.out.println("Size: " + mutableLangs.size());
        System.out.println("Contains Go? " + mutableLangs.contains("Go"));
        System.out.println("Elements:");
        for (String lang : mutableLangs) {
            System.out.println(lang);
        }
    }
}