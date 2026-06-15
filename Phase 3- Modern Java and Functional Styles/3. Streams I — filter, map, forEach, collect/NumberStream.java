import java.util.*;
import java.util.stream.*;

public class NumberStream {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) 
            if (n % i == 0) 
                return false;
        return true;
    }
    static int digitSum(int n) {
        int s = 0; 
        while (n > 0) { 
            s += n % 10; n /= 10; 
        } return s;
    }

    public static void main(String[] args) {
        var primes = IntStream.rangeClosed(1, 50).filter(NumberStream::isPrime).boxed().toList();
        System.out.println("1. Prime Numbers: ");
        System.out.println(primes);

        var perfectSquares = IntStream.rangeClosed(1, 50).filter(n -> Math.sqrt(n) == (int) Math.sqrt(n)).boxed().toList();
        System.out.println("\n2. Perfect Squares: ");
        System.out.println(perfectSquares);

       var multiplesOf7 = IntStream.rangeClosed(1, 50).map(n -> n * 7).limit(10).boxed().toList();
        System.out.println("\n3. First 10 Multiples of 7: ");
        System.out.println(multiplesOf7);

        var digitSumSeven = IntStream.rangeClosed(1, 50).filter(n -> digitSum(n) == 7).boxed().toList();
        System.out.println("\n4. Numbers with Digit Sum = 7:");
        System.out.println(digitSumSeven);

        ArrayList<Integer> fibonacci = new ArrayList<>();
        int a = 0, b = 1;
        while (a <= 50) {
            fibonacci.add(a);
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println("\n5. Fibonacci Numbers up to 50:");
        System.out.println(fibonacci);
    }
}