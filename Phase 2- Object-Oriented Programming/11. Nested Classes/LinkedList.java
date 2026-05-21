public class LinkedList<T>{
    private Node<T> head;
    public static class Node<T>{
            private T data;
            private Node<T> next;

            public Node(T data){
                this.data=data;
                this.next=null;
            }
        }
    public LinkedList<T> addFirst(T data){
        var newNode = new Node<T>(data);
        newNode.next=this.head;
        this.head=newNode;
        return this;
    }
    public LinkedList<T> addLast(T data){
        var newNode = new Node<T>(data);
        var current=this.head;
        if(current==null){
            this.head=newNode;
            return this;
        }
        while(current.next!=null){
            current=current.next;
        }
        current.next=newNode;
        return this;
    }
    public LinkedList<T> removeFirst(){
        if(this.head==null){
            return null;
        }
        T data=this.head.data;
        this.head=this.head.next;
        return this;
    }
    public void printAll(){
        var current=this.head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
    public int size(){
        int count=0;
        var current=this.head;
        while(current!=null){
            count++;
            current=current.next;
        }
        return count;
    }
    public static void main(String[] args){
        var list = new LinkedList<>();
        list=list.addFirst(58);
        list=list.addLast("apple");
        list=list.addLast(32.93);
        list.printAll();
        System.out.println("Size: "+list.size());
        list=list.addFirst(92);
        list=list.addLast("banana");
        list.printAll();
        System.out.println("Size: "+list.size());
        list=list.removeFirst();
        list.printAll();
        System.out.println("Size: "+list.size());
    }
}
