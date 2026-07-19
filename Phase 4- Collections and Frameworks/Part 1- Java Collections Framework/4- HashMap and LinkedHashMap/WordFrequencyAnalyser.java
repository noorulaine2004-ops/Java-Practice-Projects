import java.util.*;
import java.util.stream.*;
 
public class WordFrequencyAnalyser {
    private final Map<String, Integer> counts = new LinkedHashMap<>();
 
    public void analyse(String text) {
        counts.clear();
        for (String token : text.toLowerCase().replaceAll("[^a-z0-9 ]"," ").split("\\s+"))
            if (token.length() >= 3) counts.merge(token, 1, Integer::sum);
    }
 
    public int getCount(String word) { return counts.getOrDefault(word.toLowerCase(), 0); }
 
    public List<String> topN(int n) {
        return counts.entrySet().stream()
            .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
            .limit(n).map(Map.Entry::getKey).collect(Collectors.toList());
    }
 
    public Map<Character, Long> firstLetterStats() {
        return counts.keySet().stream()
            .collect(Collectors.groupingBy(w -> w.charAt(0), Collectors.counting()));
    }
 
    public void printReport() {
        System.out.println("=== Word Frequency Report ===");
        System.out.println("Total unique words (>=3 chars): " + counts.size());
        System.out.println("Top 10:");
        topN(10).forEach(w -> System.out.printf("  %-20s %d%n", w, counts.get(w)));
        System.out.println("\nBy first letter:");
        new TreeMap<>(firstLetterStats()).forEach((c,n) -> System.out.printf("  %c: %d words%n",c,n));
    }
 
    public static void main(String[] args) {
        var a = new WordFrequencyAnalyser();
        a.analyse("Java is a powerful and versatile programming language. Java is used " +
            "to build web applications enterprise software and Android apps. The Java " +
            "language is designed to have few implementation dependencies. Java programs " +
            "are compiled to bytecode that can run on any Java Virtual Machine. Java is " +
            "one of the most popular languages for backend development.");
        a.printReport();
        System.out.println("\nCount of 'java': " + a.getCount("java"));
    }
}
