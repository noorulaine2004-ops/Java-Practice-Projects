import java.util.*;
 
public class PostFixEvaluator {
    public static double evaluate(String expression) {
        Deque<Double> stack = new ArrayDeque<>();
        for (String token : expression.trim().split("\\s+")) {
            switch (token) {
                case "+" -> { double b=stack.pop(); stack.push(stack.pop()+b); }
                case "-" -> { double b=stack.pop(); stack.push(stack.pop()-b); }
                case "*" -> { double b=stack.pop(); stack.push(stack.pop()*b); }
                case "/" -> { double b=stack.pop(); if(b==0) throw new ArithmeticException("Div by zero"); stack.push(stack.pop()/b); }
                default  -> {
                    try { stack.push(Double.parseDouble(token)); }
                    catch (NumberFormatException e) { throw new IllegalArgumentException("Invalid token: "+token); }
                }
            }
        }
        if (stack.size()!=1) throw new IllegalArgumentException("Invalid expression");
        return stack.pop();
    }
    public static void main(String[] args) {
        System.out.printf("3 4 +               = %.1f%n", evaluate("3 4 +"));
        System.out.printf("5 1 2 + 4 * + 3 -   = %.1f%n", evaluate("5 1 2 + 4 * + 3 -"));
        System.out.printf("2 3 4 * +           = %.1f%n", evaluate("2 3 4 * +"));
        System.out.printf("15 7 1 1 + - / 3 * 2 1 1 + + - = %.1f%n", evaluate("15 7 1 1 + - / 3 * 2 1 1 + + -"));
    }
}
