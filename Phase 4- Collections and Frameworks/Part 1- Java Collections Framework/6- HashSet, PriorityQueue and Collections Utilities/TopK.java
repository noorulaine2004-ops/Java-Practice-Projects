import java.util.*;
import java.util.stream.*;
 
public class TopK {
 
    // Problem 1: K Largest from array — min-heap of size K
    public static List<Integer> kLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int n : arr) {
            if (minHeap.size() < k) {
                minHeap.offer(n);
            } else if (n > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(n);
            }
        }
        List<Integer> res = new ArrayList<>(minHeap);
        res.sort(Comparator.reverseOrder());
        return res;
    }
 
    // Problem 2: K most frequent words
    public static List<String> kMostFrequent(List<String> words, int k) {
        Map<String,Integer> freq = new HashMap<>();
        for (String w : words) freq.merge(w, 1, Integer::sum);
        // min-heap by frequency — keeps top K highest frequencies
        PriorityQueue<Map.Entry<String,Integer>> pq = new PriorityQueue<>(
            Comparator.comparingInt(Map.Entry::getValue));
        for (Map.Entry<String,Integer> e : freq.entrySet()) {
            pq.offer(e);
            if (pq.size() > k) pq.poll();
        }
        List<String> res = new ArrayList<>();
        while (!pq.isEmpty()) res.add(0, pq.poll().getKey() + " (" + freq.get(pq.isEmpty() ? res.get(res.size()-1).split(" ")[0] : pq.peek().getKey()) + "x)");
        // cleaner approach:
        res.clear();
        freq.entrySet().stream()
            .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
            .limit(k)
            .forEach(e -> res.add(e.getKey() + " (" + e.getValue() + "x)"));
        return res;
    }
 
    // Problem 3: Merge K sorted lists
    public static List<Integer> mergeKSorted(List<List<Integer>> lists) {
        // PriorityQueue of int[]{value, listIndex, elemIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < lists.size(); i++)
            if (!lists.get(i).isEmpty()) pq.offer(new int[]{lists.get(i).get(0), i, 0});
        List<Integer> result = new ArrayList<>();
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            result.add(curr[0]);
            int li = curr[1], ei = curr[2] + 1;
            if (ei < lists.get(li).size()) pq.offer(new int[]{lists.get(li).get(ei), li, ei});
        }
        return result;
    }
 
    public static void main(String[] args) {
        // Test 1
        int[] arr = new int[500_000];
        Random rnd = new Random(42);
        for (int i=0;i<arr.length;i++) arr[i] = rnd.nextInt(1_000_000);
        System.out.println("Top 5 largest: " + kLargest(arr, 5));
 
        // Test 2
        List<String> ws = Arrays.asList("java","python","java","go","java","python","rust","python","kotlin","go","go");
        System.out.println("Top 3 frequent: " + kMostFrequent(ws, 3));
 
        // Test 3
        List<List<Integer>> lists = Arrays.asList(
            Arrays.asList(1, 4, 7, 10),
            Arrays.asList(2, 5, 8, 11),
            Arrays.asList(3, 6, 9, 12));
        System.out.println("Merged: " + mergeKSorted(lists));
    }
}
