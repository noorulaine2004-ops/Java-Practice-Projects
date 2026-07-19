import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class ListPerformer {

    public static void main(String[] args) {

        final int WARMUP = 10000;
        final int SIZE = 100000;

        // JVM Warm-up
        ArrayList<Integer> warmArray = new ArrayList<>();
        LinkedList<Integer> warmLinked = new LinkedList<>();

        for (int i = 0; i < WARMUP; i++) {
            warmArray.add(0, i);
            warmLinked.add(0, i);
        }

        // Test 1: Front Insertion
        ArrayList<Integer> arrayList = new ArrayList<>();

        long start = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            arrayList.add(0, i);
        }
        long arrayFrontTime = System.currentTimeMillis() - start;

        LinkedList<Integer> linkedList = new LinkedList<>();

        start = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            linkedList.addFirst(i);
        }
        long linkedFrontTime = System.currentTimeMillis() - start;

        // Prepare for Test 2
        arrayList.clear();
        linkedList.clear();

        for (int i = 0; i < SIZE; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        Random random = new Random();

        // Warm-up random access
        for (int i = 0; i < WARMUP; i++) {
            int index = random.nextInt(WARMUP);
            arrayList.get(index);
            linkedList.get(index);
        }

        // Test 2: Random Access
        start = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            int index = random.nextInt(SIZE);
            arrayList.get(index);
        }
        long arrayAccessTime = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            int index = random.nextInt(SIZE);
            linkedList.get(index);
        }
        long linkedAccessTime = System.currentTimeMillis() - start;

        // Results
        System.out.printf("%-30s %-15s %-15s%n", "Operation", "ArrayList(ms)", "LinkedList(ms)");
        System.out.printf("%-30s %-15d %-15d%n", "Add 100000 at Front", arrayFrontTime, linkedFrontTime);
        System.out.printf("%-30s %-15d %-15d%n", "100000 Random Access", arrayAccessTime, linkedAccessTime);
    }
}

/*
Explanation:

1. ArrayList
   - Uses a dynamic array.
   - Adding at the front shifts all existing elements, making it O(n).
   - Random access is O(1) because elements are stored contiguously.

2. LinkedList
   - Uses a doubly linked list.
   - Adding at the front is O(1) by updating node references.
   - Random access is O(n) because it traverses nodes to reach an index.

*/