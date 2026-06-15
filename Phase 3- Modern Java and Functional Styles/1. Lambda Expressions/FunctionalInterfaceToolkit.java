import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.*;

public class FunctionalInterfaceToolkit{
    public static void main(String[] args){

        Predicate<String> isPalindrome = s -> s.toLowerCase().equals(new StringBuilder(s.toLowerCase()).reverse().toString());
        System.out.println(isPalindrome.test("Malayalam")); 
        System.out.println(isPalindrome.test("Racecar")); 
        System.out.println(isPalindrome.test("Randomised")); 

        Predicate<Integer> isPrime = n -> { 
            if(n<=1) return false;
            for(int i=2; i<=Math.sqrt(n); i++){
                if(n%i==0) return false;
            }
            return true;
        };
        System.out.println(isPrime.test(13));
        System.out.println(isPrime.test(55));
        System.out.println(isPrime.test(93));

        Function<String, String> titleCase = s -> {
            String[] words=s.split(" ");
            StringBuilder sb= new StringBuilder();
            for(String word:words){
                if(word!=null && !word.isEmpty())
                sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase()).append(" ");
            }
            return sb.toString().trim();
        };
        System.out.println(titleCase.apply("hello world"));
        System.out.println(titleCase.apply("welcome on board"));
        System.out.println(titleCase.apply("nice to see you, lemon"));

        Function<Integer, Integer> fibonacci  = n -> {
            if(n<=0) return 0;
            if (n==1) return 1;
            int a=0,b=1;
            for(int i=2;i<=n;i++){
                int c=a+b;
                a=b;
                b=c;
            }
            return b;
        };
        System.out.println(fibonacci.apply(10));
        System.out.println(fibonacci.apply(34));
        System.out.println(fibonacci.apply(21));

        Consumer<String[]> printTable = a -> {
            for(int i=0;i<a.length;i++)
                System.out.printf("%2d. %s%n", i+1,a[i]);
            };
           printTable.accept(new String[]{"apple","orange","banana"});

        Supplier<String> timestamp = () ->  
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss"));
            System.out.println("Current time: "+timestamp.get());
    }
}