public class Animal{
    protected String name;
    protected int age;
    public Animal(String name,int age){
        this.name=name;
        this.age=age;
    }
    protected Animal[] animals= new Animal[20];
    protected int count;

    public void eat(){
        System.out.println(name+" is eating");
    }
    public void describe(){
        System.out.println("it is "+name+" of "+age +" years of age");
    }
    public void addAnimal(Animal a){
        if (count<animals.length) 
            animals[count++]=a;
    }
    public void feedAll(){
        for(int i=0;i<count;i++){
            System.out.println(animals[i].name+" is fed ");
        }  
    }
    public void listAnimals(){
        for(int i=0;i<count;i++){
            animals[i].describe();
        }
    }
    public int countByType(String type){
        int c=0;
        for(int i=0;i<count;i++){
            if (type.equals("Dog")&& animals[i] instanceof Dog) c++;
            if (type.equals("Cat")&& animals[i] instanceof Cat) c++;
            if (type.equals("Bird")&& animals[i] instanceof Bird) c++;
        }
        System.out.println("the number of "+type+"s present is "+c);
        return c;
    }
    public static void main(String[] args) {
        var a=new Animal("name",0);
        a.addAnimal(new Dog("Rex",3,"Lab"));
        a.addAnimal(new Dog("Mike",4,"Shitzu"));
        a.addAnimal(new Dog("Betti",5,"Golden Retriever"));
        a.addAnimal(new Cat("Luna",2,"Indoor"));
        a.addAnimal(new Cat("Hagrid",2,"Persian"));
        a.addAnimal(new Bird("Polly",1,"Parrot"));
        a.feedAll();
        a.listAnimals();
        a.countByType("Dog");   
    }
}

class Dog extends Animal{
        private String type;
     public Dog(String name, int age, String type) {
        super(name, age); 
        this.type = type;
    } 
       @Override
    public void eat() {
        System.out.println(name + " is eating dog food ");
    }
        @Override
    public void describe() {
        super.describe();
        System.out.println(" Type is " + type);
    }
}
class Cat extends Animal{
        private String type;
     public Cat(String name, int age, String type) {
        super(name, age); 
        this.type = type;
    } 
       @Override
    public void eat() {
        System.out.println(name + " is eating cat food ");
    }
        @Override
    public void describe() {
        super.describe();
        System.out.println(" Type is " + type);
    }
}
class Bird extends Animal{
        private String type;
     public Bird(String name, int age, String type) {
        super(name, age); 
        this.type = type;
    } 
       @Override
    public void eat() {
        System.out.println(name + " is eating bird food ");
    }
        @Override
    public void describe() {
        super.describe();
        System.out.println(" Type is " + type);
    }
}
