public class MathUtilis
{
    static int fact(int n)
    {
        int a=1;
        for(int i=1;i<=n;i++)
        {
                  a *= i;
        }return a;
    }
    static boolean isPrime(int n)
    {
        if (n <= 1) return false;
         for (int i=2;i*i<=n;i++)
         {
            if (n % i == 0)
                return false;
         }
        return true;
    }
    static int max(int a, int b)
    {
        return (a > b) ? a : b;
    }
    static double power(double base,double exp)
    {
        return Math.pow(base, exp);
    }

    public static void main (String[] args)
{
    System.out.println(fact(5));
    System.out.println(isPrime(23));
    System.out.println(max(61,89));
    System.out.println(power(2.34,56.78));
}
}