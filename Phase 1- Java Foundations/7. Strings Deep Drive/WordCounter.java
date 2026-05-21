public class WordCounter{
    static void sentence (String s){
    String a[]= s.split(" ");
        System.out.println("the number of words is: " + a.length);
    s.replace(" ","");
    System.out.println(s);
       System.out.println("the number of characters is: " + s.length());
     String longest="";
         int count=0;
       for(int i=0;i<a.length;i++){
        if(a[i].length()==longest.length()){
            longest=a[i];
            count++;
        }
    }System.out.println("the longest word is: " + longest);
    }
    public static void main(String[] args){
        String s="the quick brown fox jumps over the lazy dog";
        sentence(s);
    }
}
