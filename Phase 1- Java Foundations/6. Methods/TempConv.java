public class TempConv
{
    static double ctof(double c)
    {
        return (c*9/5)+32;
    }
    static double ftoc(double f)
    {
        return(f-32)*5/9;
    }
    public static void main (String[] args){
        System.out.println("farenheit temp is"+ctof(5));
        System.out.println("celsius temp is"+ftoc(100));
    
    }
}