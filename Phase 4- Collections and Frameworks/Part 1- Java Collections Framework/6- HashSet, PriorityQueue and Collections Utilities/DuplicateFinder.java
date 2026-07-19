import java.util.*;
import java.util.stream.*;
 
public class DuplicateFinder {
    public static <T> List<T> findDuplicates(List<T> list) {
        Set<T> seen = new HashSet<>();
        Set<T> dupes = new LinkedHashSet<>();
        for (T item : list) if (!seen.add(item)) dupes.add(item);
        return new ArrayList<>(dupes);
    }
    public static <T> List<T> removeDuplicatesKeepOrder(List<T> list) {
        return new ArrayList<>(new LinkedHashSet<>(list));
    }
    public static <T> Map<T, Integer> countOccurrences(List<T> list) {
        Map<T, Integer> counts = new LinkedHashMap<>();
        for (T item : list) counts.merge(item, 1, Integer::sum);
        return counts;
    }
    public static <T> boolean hasDuplicates(List<T> list) {
        return new HashSet<>(list).size() < list.size();
    }
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,2,4,3,5,1,6,2);
        System.out.println("Duplicates:      " + findDuplicates(nums));
        System.out.println("Unique ordered:  " + removeDuplicatesKeepOrder(nums));
        System.out.println("Counts:          " + countOccurrences(nums));
        System.out.println("Has duplicates:  " + hasDuplicates(nums));
        List<String> words = Arrays.asList("apple","banana","apple","cherry","banana","apple");
        System.out.println("\nWord dupes:  " + findDuplicates(words));
        System.out.println("Word counts: " + countOccurrences(words));
    }
}
