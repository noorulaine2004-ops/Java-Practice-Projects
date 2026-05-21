public class UsernameValidator{
    static boolean isValidUsername(String s){
        if(s.length()<5 || s.length()>15)
            return false;
        if(s.contains(" "))
            return false;
        if(Character.isDigit(s.charAt(0)))
            return false;
        return true;        
    }
    public static void main(String[] args){
        String s="1ravi";
        System.out.println(isValidUsername(s));
    }
}