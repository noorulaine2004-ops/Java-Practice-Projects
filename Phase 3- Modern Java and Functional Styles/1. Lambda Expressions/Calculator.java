import java.util.function.BinaryOperator;
 
public class Calculator {
    public double compute(double a, double b, BinaryOperator<Double> op) {
        return op.apply(a, b);
    }
 
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        BinaryOperator<Double> add        = (a, b) -> a + b;
        BinaryOperator<Double> subtract   = (a, b) -> a - b;
        BinaryOperator<Double> multiply   = (a, b) -> a * b;
        BinaryOperator<Double> divide     = (a, b) -> {
            if (b == 0) throw new ArithmeticException("Cannot divide by zero");
            return a / b;
        };
        BinaryOperator<Double> power      = (a, b) -> Math.pow(a, b);
        BinaryOperator<Double> modulo     = (a, b) -> a % b;
        BinaryOperator<Double> average    = (a, b) -> (a + b) / 2;
        BinaryOperator<Double> hypotenuse = (a, b) -> Math.sqrt(a*a + b*b);
 
        System.out.printf("7 + 8 = %.2f%n", calc.compute(7,8, add));
        System.out.printf("13 - 6 = %.2f%n", calc.compute(13,6, subtract));
        System.out.printf("5 * 9 = %.2f%n", calc.compute(5,9, multiply));
        System.out.printf("10 / 2 = %.2f%n", calc.compute(10, 2, divide));
        System.out.printf("2 ^ 8 = %.2f%n", calc.compute(2, 8, power));
        System.out.printf("10 %% 3 = %.2f%n", calc.compute(10, 3, modulo));
        System.out.printf("avg(12,72) = %.2f%n", calc.compute(12, 72, average));
        System.out.printf("hyp(2, 1) = %.2f%n", calc.compute(2,1, hypotenuse)); 
    }
}
