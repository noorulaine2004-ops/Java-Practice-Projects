public class Buggy {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

       // for (int i = 0; i <= numbers.length; i++) {  // Bug 1: array index out of bound exception
             for (int i = 0; i < numbers.length; i++) {  // bug 1 fixed
            sum = sum + numbers[i];

        }
        System.out.println("Sum: " + sum);

       // String name = null; null pointer exception
            String name = "Clementine";  // bug 2 fixed
        System.out.println(name.length());   // Bug 2

       // String numStr = "42abc"; Bug 3 : contain both number and string in integer parsing
        String numStr = "42";// Bug 3 fixed
       int num = Integer.parseInt(numStr);   // Bug 3 

        //int result = 10 / 0;                  // Bug 4 : divide by zero exception
        int result = 10 / 5 ;                    // bug 4 fixed
        
       // boolean flag = "true";                // Bug 5 : not a string
       boolean flag = true;                     // bug 5 fixed
    }
}
