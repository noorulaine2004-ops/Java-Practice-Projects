public class GradeTracker{
    public static void main(String[] args) {
       int score[]={45,33,72,90,51,86,15};
       int average=0;
       for(int i=0;i<score.length;i++){
           average+=score[i];
       }
       average/=score.length;
       System.out.println("Average score is "+average);
       int highest=0;
       for(int i=0;i<score.length;i++){
       if(score[i]>highest)
        highest=score[i];
       }
       System.out.println("Highest score is "+highest);
       int count=0;
       for(int i=0;i<score.length;i++){
        if(score[i]>average){
            count++;
        }
       }
       System.out.println("no. of students scored above the average is "+count);
    }
}