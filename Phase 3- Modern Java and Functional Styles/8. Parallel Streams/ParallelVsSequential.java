import java.util.*;
import java.util.stream.*;
 
public class ParallelVsSequential{
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) 
            if (n % i == 0) 
                return false;
        return true;
    }
    static boolean isPerfectSquare(int n) {
        if (n < 0) return false;
        int sqrt = (int) Math.sqrt(n);
        return sqrt * sqrt == n;
    }
    static boolean isPalindrome(int n) {
        String s = String.valueOf(Math.abs(n));
        return s.equals(new StringBuilder(s).reverse().toString());
    }
     static long time(Runnable task) {
        long start = System.currentTimeMillis();
        task.run();
        return System.currentTimeMillis() - start;
    }
 
    public static void main(String[] args) {
        int SIZE = 2_000_000;
        var rng = new Random(42);
        List<Integer> data = IntStream.generate(() -> rng.nextInt(100_000)).limit(SIZE).boxed().collect(Collectors.toList());
 
        data.stream().filter(ParallelVsSequential::isPrime).count();
        data.parallelStream().filter(ParallelVsSequential::isPrime).count();
 
        long[] primeCount = {0};
        long seqTime1 = time(() -> primeCount[0] = data.stream().filter(ParallelVsSequential::isPrime).count());
        long parTime1 = time(() -> primeCount[0] = data.parallelStream().filter(ParallelVsSequential::isPrime).count());
        System.out.printf("1. Primes: %d | Seq: %dms | Par: %dms%n", primeCount[0], seqTime1, parTime1);
 
        long[] sqSum = {0};
        long seqTime2 = time(() -> sqSum[0] = data.stream().filter(ParallelVsSequential::isPerfectSquare).mapToLong(Integer::longValue).sum());
        long parTime2 = time(() -> sqSum[0] = data.parallelStream().filter(ParallelVsSequential::isPerfectSquare).mapToLong(Integer::longValue).sum());
        System.out.printf("2. PerfSq sum: %d | Seq: %dms | Par: %dms%n", sqSum[0], seqTime2, parTime2);
 
        long[] palCount = {0};
        long seqTime3 = time(() -> palCount[0] = data.stream().filter(ParallelVsSequential::isPalindrome).distinct().count());
        long parTime3 = time(() -> palCount[0] = data.parallelStream().filter(ParallelVsSequential::isPalindrome).distinct().count());
        System.out.printf("3. Palindromes: %d | Seq: %dms | Par: %dms%n", palCount[0], seqTime3, parTime3);
    }
}
