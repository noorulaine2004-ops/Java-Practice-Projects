import java.util.*;

public class LeaderBoard{

TreeMap<Integer,List<String>> board=new TreeMap<>(Collections.reverseOrder());

public void addScore(String player,int score){
board.computeIfAbsent(score,k->new ArrayList<>()).add(player);
}

public void updateScore(String player,int old,int newScore){
List<String> list=board.get(old);
if(list!=null){
list.remove(player);
if(list.isEmpty()){
board.remove(old);
}
}
addScore(player,newScore);
}

public Optional<Integer> getScore(String player){
for(Map.Entry<Integer,List<String>> entry:board.entrySet()){
if(entry.getValue().contains(player)){
return Optional.of(entry.getKey());
}
}
return Optional.empty();
}

public int getRank(String player){
int rank=1;
for(Map.Entry<Integer,List<String>> entry:board.entrySet()){
if(entry.getValue().contains(player)){
return rank;
}
rank+=entry.getValue().size();
}
return -1;
}

public void printTopN(int n){
int rank=1;
int count=0;
for(Map.Entry<Integer,List<String>> entry:board.entrySet()){
for(String player:entry.getValue()){
if(count==n){
return;
}
System.out.println("Rank "+rank+": "+player+" Score: "+entry.getKey());
count++;
}
rank+=entry.getValue().size();
}
}

public static void main(String[] args){

LeaderBoard lb=new LeaderBoard();

lb.addScore("Alice",95);
lb.addScore("Bob",90);
lb.addScore("Charlie",98);
lb.addScore("David",88);
lb.addScore("Eva",92);
lb.addScore("Frank",90);
lb.addScore("Grace",85);
lb.addScore("Helen",98);
lb.addScore("Ian",80);
lb.addScore("Jack",87);

lb.updateScore("Bob",90,96);
lb.updateScore("Grace",85,91);

System.out.println("Top 5 Players:");
lb.printTopN(5);

System.out.println();

System.out.println("Charlie's Score: "+lb.getScore("Charlie"));
System.out.println("Bob's Score: "+lb.getScore("Bob"));

System.out.println();

System.out.println("Charlie's Rank: "+lb.getRank("Charlie"));
System.out.println("Bob's Rank: "+lb.getRank("Bob"));
System.out.println("Frank's Rank: "+lb.getRank("Frank"));
System.out.println("Ian's Rank: "+lb.getRank("Ian"));
}
}