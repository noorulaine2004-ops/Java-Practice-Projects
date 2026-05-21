public class StringUtilis{
        static boolean isPalindrome(String s){
            return s.equals(reverse(s));
        }
        static int countVowels(String s){
           int count=0;
           for(int i=0;i<s.length();i++){
             char c=s.charAt(i);
             if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                count++;
             }
            }return count;
        }  
        static String reverse(String s){
            String rev="";
            for( int i=s.length()-1;i>=0;i--){
                rev=s.charAt(i)+rev;
                }return rev;
            }
        public static void main(String[] args){
            String s="racecar";
            System.out.println(isPalindrome(s));
            System.out.println(countVowels(s));
            System.out.println(reverse(s));
        }
}