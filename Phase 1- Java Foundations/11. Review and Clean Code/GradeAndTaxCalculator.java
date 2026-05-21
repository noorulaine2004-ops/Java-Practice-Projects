/*public class Mess {
    public static void main(String[] args) {
        int x=100; int y=0;
        if(x>90){y=4;}else if(x>80){y=3;}else if(x>70){y=2;}
        else if(x>60){y=1;}else{y=0;}
        String[] g={"F","D","C","B","A"};
        System.out.println("grd="+g[y]);
        double z=x*0.18;
        System.out.println("tax="+z);
    }
}*/

public class GradeAndTaxCalculator {
    static void gradePointer(int score){
        String[] grade={"F","D","C","B","A"};
        int pointer=0;
        if(score>90)
            pointer=4;
        else if(score>80)
            pointer=3;
        else if(score>70)
            pointer=2;
        else if(score>60)
            pointer=1;
        else
            pointer=0;
        System.out.println("Grade of the obtained score "+score+" is "+grade[pointer]);
    }
    static void taxCalculator(int score){
        double tax=score*0.18;
        System.out.println("tax of the obtained score "+score+" is "+tax);
    }
    public static void main(String[] args) {
        int score=100;
        gradePointer(score);
        taxCalculator(score);
    }
}
