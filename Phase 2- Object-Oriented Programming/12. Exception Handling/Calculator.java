public class Calculator{
    static class DivisionByZeroException extends ArithmeticException{
        public DivisionByZeroException(double b){
            super("Cannot be divided by zero.");
        }
    }
    static class ParseException extends ArithmeticException{
        public ParseException(String b, int c){
            super("Invalid number format.");
        }
    }
    public double safeDivide(double a,double b){
        if(b==0){throw new DivisionByZeroException(b);
        }
        return a/b;
        }
    public double parseAndDivide(String a,String b){
        double num1,num2;
        try{
            num1=Double.parseDouble(a);
            num2=Double.parseDouble(b);
        }
        catch(NumberFormatException e){
            throw new ParseException("Invalid number format.",0);
        }
        return safeDivide(num1,num2);
    }
    public static void main(String[] args){ 
        Calculator calc = new Calculator();
        try {
            System.out.println("10 / 2 = "+ calc.safeDivide(10, 2));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("10 / 0 = "+ calc.safeDivide(10, 0));
            }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("\"10\" / \"abc\" = "+ calc.parseAndDivide("10", "abc"));
            }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("\"10\" / \"2\" = "+ calc.parseAndDivide("10", "2"));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}