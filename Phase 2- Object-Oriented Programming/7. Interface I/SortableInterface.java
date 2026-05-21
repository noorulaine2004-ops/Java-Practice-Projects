interface Comparable2<T>{
    int compareTo(T other);
    }
class Student implements Comparable2<Student>{
    double gpa;
    String name;
    public Student(double gpa,String name){
        this.gpa=gpa;
        this.name=name;
    }
    @Override
    public int compareTo(Student other)
    {
        return Double.compare(this.gpa, other.gpa);
    }
    @Override
    public String toString() {
        return name + " (GPA: " + gpa + ")";
    }
}
class Product implements Comparable2<Product>{
    double price;
    String name;
    public Product(double price,String name){
        this.price=price;
        this.name=name;
    }
    @Override
    public int compareTo(Product other)
    {
        return Double.compare(this.price, other.price);
    }
    @Override
    public String toString() {
        return name + " (Price: " + price + ")";
    }
}
class Sort{
    public static void bubbleSort(Comparable2[] items){
        int n=items.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if (items[j].compareTo(items[j + 1]) > 0) {
                    Comparable2 temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }
    }
}
public class SortableInterface {
    public static void main(String[] args) {
        Student[] students = {
            new Student(7.3,"Alice"),
            new Student(8.4,"Bob"),
            new Student(9.1,"Charlie")
        };
        System.out.println("Before sorting Students:");
        for (Student s : students) {
            System.out.println(s);
        }
        Sort.bubbleSort(students);
        System.out.println("\nAfter sorting Students:");
        for (Student s : students) {
            System.out.println(s);
        }

        Product[] products = {
            new Product(150000,"Laptop"),
            new Product(50000,"Phone"),
            new Product(25000,"Tablet")
        };
        System.out.println("\nBefore sorting Products:");
        for (Product p : products) {
            System.out.println(p);
        }
        Sort.bubbleSort(products);
        System.out.println("\nAfter sorting Products:");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}