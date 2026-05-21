public class GradeClassifier{
    public static void main(String[] args){
        var a=72;
        if(a>=90 && a<=100){
            System.out.println("A - Excellent!");}
        else if(a>=80 && a<=89){
            System.out.println("B - Good!");}
         else if(a>=70 && a<=79){
            System.out.println("C - Average");}
         else if(a>=60 && a<=69){
            System.out.println("D - Below Average");}
         else{
            System.out.println("F - Failed");}
        if(a>=60 && a<=100){
            System.out.println("passed");}
}}