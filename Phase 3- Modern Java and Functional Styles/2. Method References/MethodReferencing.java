 import java.util.*;
 import java.util.function.*;

 public class MethodReferencing{
    public static void main(String[] args) { 
    Function<String, Integer> f1    = Integer::parseInt;
    Consumer<Object> f2             = System.out::println;
    Function<String, String> f3     = String::toUpperCase;
    Function<String, String> f4     = String::trim;
    Predicate<String> f5            = String::isEmpty;
    Function<Double, Double> f6     = Math::sqrt;
    Supplier<ArrayList<String>> f7  = ArrayList::new;
    Function<String, char[]> f8     = String::toCharArray;
    BiFunction<String,String,Boolean> f9 = String::startsWith;
    Function<Integer, String> f10   = String::valueOf;

  f2.accept(f1.apply("112345"));
  f2.accept(f3.apply("Hello world"));
  f2.accept(f4.apply("Hello world"));
  f2.accept(f5.test(""));
  f2.accept(f6.apply(144.0));
  ArrayList<String> list = f7.get();
  list.add("Hello");
  f2.accept(list);
  f2.accept(Arrays.toString(f8.apply("Hello world")));
  f2.accept(f9.apply("Hello world","Hell"));
  f2.accept(f10.apply(3456));  
 }}