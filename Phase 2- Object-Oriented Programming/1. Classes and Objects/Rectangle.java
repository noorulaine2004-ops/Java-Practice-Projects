public class Rectangle{
    double width;
    double height;

    Rectangle(double width,double height){
        this.width=width;
        this.height=height;
    }

    double area(){
        return width*height;
    }
    double perimeter(){
        return 2*(width+height);
    }
    boolean isSquare(){
        return width==height;
    }
    void describe(){
        System.out.printf("Width: %-10.2f, Height: %-10.2f, Area: %-10.2f, Perimeter: %-10.2f\n",width, height, area(), perimeter());
    }
    public static void main(String[] args){
        var rect1=new Rectangle(5,5);
        var rect2=new Rectangle(4,7);
        var rect3=new Rectangle(10,3);

        rect1.describe();
        System.out.println("Is rectangle1 with dimensions "+rect1.width+"x"+rect1.height+" a square? "+rect1.isSquare());

        rect2.describe();
        System.out.println("Is rectangle2 with dimensions "+rect2.width+"x"+rect2.height+" a square? "+rect2.isSquare());

        rect3.describe();
        System.out.println("Is rectangle3 with dimensions "+rect3.width+"x"+rect3.height+" a square? "+rect3.isSquare());
    }
}