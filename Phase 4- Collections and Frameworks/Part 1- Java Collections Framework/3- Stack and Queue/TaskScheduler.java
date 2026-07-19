import java.util.ArrayDeque;
import java.util.Queue;

public class TaskScheduler{

record Task(int id,String name,int priority,String assignee){}

Queue<Task> queue=new ArrayDeque<>();

public void submit(Task t){
queue.offer(t);
}

public Task processNext(){
return queue.poll();
}

public void processAll(){
while(!queue.isEmpty()){
System.out.println(queue.poll());
}
}

public Task peekNext(){
return queue.peek();
}

public int pending(){
return queue.size();
}

public void printQueue(){
for(Task t:queue){
System.out.println(t);
}
}

public static void main(String[] args){

TaskScheduler scheduler=new TaskScheduler();

scheduler.submit(new Task(1,"Login Module",1,"Alice"));
scheduler.submit(new Task(2,"Database Setup",2,"Bob"));
scheduler.submit(new Task(3,"API Development",1,"Charlie"));
scheduler.submit(new Task(4,"Testing",3,"David"));
scheduler.submit(new Task(5,"Bug Fix",2,"Eva"));
scheduler.submit(new Task(6,"UI Design",1,"Frank"));
scheduler.submit(new Task(7,"Deployment",2,"Grace"));
scheduler.submit(new Task(8,"Documentation",3,"Helen"));

System.out.println("Next Task:");
System.out.println(scheduler.peekNext());

System.out.println("\nProcessing 3 Tasks:");
System.out.println(scheduler.processNext());
System.out.println(scheduler.processNext());
System.out.println(scheduler.processNext());

System.out.println("\nPending Tasks:");
scheduler.printQueue();

System.out.println("\nProcessing Remaining Tasks:");
scheduler.processAll();

System.out.println("\nPending: "+scheduler.pending());
}
}