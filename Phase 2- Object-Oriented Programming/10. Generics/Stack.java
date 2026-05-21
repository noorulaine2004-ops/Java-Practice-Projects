public class Stack<T>{
    private Object[] data;
    private int top=-1;

    public Stack(int c){
        data=new Object[c];
    }
    public void push(T item){
        if(top>=data.length-1) 
            throw new RuntimeException("Overflow: Stack is full");
        else
            data[++top] =item;
    }
    public T pop(){
        if(isEmpty()) 
            throw new RuntimeException("Underflow: Stack is empty");
        else
            return (T) data[top--];
    }
    public T peek(){
        if(isEmpty()) 
            throw new RuntimeException("Underflow: Stack is empty");
        else
            return (T) data[top];
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public int size(){
        return top+1;
    }
    public static void main(String[] args){
        Stack<Integer> stackint= new Stack<>(5);
        Stack<String> stackstring= new Stack<>(5);

        Integer[] primes={2,3,5,7,11};
        for (int prime : primes){
            stackint.push(prime);
            System.out.println(prime+" is pushed");
        }
        System.out.println("the top item is "+stackint.peek());
        while(!stackint.isEmpty())  {
        System.out.println(stackint.pop()+" is popped");
        }
        System.out.println("is the stack empty?\t" + stackint.isEmpty());

        String [] fruits = {"APPLE", "BANANA", "CHERRY", "CLEMENTINE", "GUAVA"};
        for(String fruit : fruits){
            stackstring.push(fruit);
            System.out.println(fruit + " is pushed");
        }
        System.out.println("the top item is "+stackstring.peek());
        while(!stackstring.isEmpty())  {
        System.out.println(stackstring.pop()+" is popped");
        }
        System.out.println("is the stack empty?\t" + stackstring.isEmpty());

    }
    }
