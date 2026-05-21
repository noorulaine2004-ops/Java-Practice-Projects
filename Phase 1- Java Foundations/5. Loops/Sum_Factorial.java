public class Sum_Factorial{
    public static void main(String[] args){
        int sum=0;
        for(int i=1;i<=100;i++){
            sum+=i;
        }
        System.out.println("the sum of all numbers from 1 to 100 is "+sum);
        int fact=1;
        for(int i=1;i<=10;i++){
            fact*=i;
        }
        System.out.println("the factorial of 10 is "+fact);
    }}
