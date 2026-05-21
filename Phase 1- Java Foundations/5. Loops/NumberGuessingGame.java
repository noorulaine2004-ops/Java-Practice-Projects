public class NumberGuessingGame{
    public static void main(String[] args){
        int secretNumber=42;
        int guess=1;
        int i=0;
        while(guess!=secretNumber){
            System.out.println(guess+" is a wrong guess");
            guess++;
            i++;}
        System.out.println("you guessed the number "+secretNumber+" in "+i+" attempts");
    }}