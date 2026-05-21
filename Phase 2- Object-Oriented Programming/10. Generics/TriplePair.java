public class TriplePair{
public record Pair <A,B>(A first,B second) {}
public record Triple <A,B,C>(A first,B second,C third) {
    public static <A,B,C>Triple<A,B,C> of(A a,B b,C c){
        return new Triple<>(a,b,c);
    } 
    public Pair<A,B> dropThird(){
        return new Pair<>(first,second);
    }}
    public static void main(String[] args) {
        Triple<String,Integer,Boolean> t1= Triple.of("Ali",3,true);
        Triple<String,Double,String> t2= Triple.of("Haya",5.65,"Hanan");

        System.out.println("first is "+ t1.dropThird());
        System.out.println("second is "+t2.dropThird());
    }
}