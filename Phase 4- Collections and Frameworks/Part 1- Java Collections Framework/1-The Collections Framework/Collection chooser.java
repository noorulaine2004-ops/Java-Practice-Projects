/*

  1. Store browser page history — order matters, duplicates allowed
        ArrayList<String> cause it presrves visit order, allows revisiting pages

  2. Store all unique words found in a document
        HashSet<String> cause rejects duplicates and time complexity is O(1)

  3. Map each student's roll number to their name (fast lookup)
        HashMap<Integer,String> cause time complexity is O(1) to get values

  4. Process customer service tickets in submission order (FIFO)
        ArrayDeque<Ticket> cause it can be used as queue and time complexity is O(1)

  5. Undo history for a text editor — most recent undone first (LIFO)
        ArrayDeque<String> cause it can be used as stack and time complexity is O(1)

  6. Sorted leaderboard: score -> player name, always sorted by score
        TreeMap<String,Integer> cause sort with key value pairs

  7. A phone book: contact name -> phone number (O(1) lookup)
        HashMap<String,String> cause time complexity is O(1) to get values

  8. A hospital emergency queue: critical patients served before others
        PriorityQueue<Patient> cause it allows custom ordering based on priority

        */