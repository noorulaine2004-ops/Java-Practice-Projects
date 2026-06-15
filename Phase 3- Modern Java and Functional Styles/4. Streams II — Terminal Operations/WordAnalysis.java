import java.util.*;
import java.util.stream.*;

public class WordAnalysis {
    public static void main(String[] args) {
        String paragraph = """
                The quick brown fox jumps over the lazy dog.
                The dog barked loudly and the fox ran away into the deep dark forest.
                """;
        List<String> words = Arrays.stream(paragraph.split("\\W+"))
                .filter(word -> !word.isEmpty())
                .toList();

        long totalWords = words.stream().count();
        System.out.println("1. Total number of words: " + totalWords);

        long uniqueWords = words.stream().map(String::toLowerCase).distinct().count();
        System.out.println("2. Unique words: " + uniqueWords);

        words.stream().max(Comparator.comparingInt(String::length)).ifPresent(word ->System.out.println("3. Longest word: " + word));

        words.stream().min(Comparator.comparingInt(String::length)).ifPresent(word ->System.out.println("4. Shortest word: " + word));

        double averageLength = words.stream().mapToInt(String::length).average().orElse(0);

        System.out.printf("5. Average word length: %.2f%n", averageLength);

        boolean longerThan12 = words.stream().anyMatch(word -> word.length() > 12);

        System.out.println("6. Any word longer than 12 characters? "+ longerThan12);

        int totalCharacters = words.stream().mapToInt(String::length).sum();

        System.out.println("7. Total character count: "+ totalCharacters);
    }
}