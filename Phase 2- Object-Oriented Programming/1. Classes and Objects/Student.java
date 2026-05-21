public class Student{
    String name;
    int rollNumber;
    double gpa;

    Student(String name,int rollNumber,double gpa){
        this.name=name;
        this.rollNumber=rollNumber;
        this.gpa=gpa;
    }

    void printDetails(){
        System.out.printf("Name: %-17s Roll NUmber: %-10d Gpa: %-10.2f\n",name,rollNumber,gpa);
    }

    boolean isTopStudent(){
        return gpa>=9.0;
    }

    void updateGpa(double newGpa){
        gpa=newGpa;
        System.out.println(name+"'s GPA updated to: "+gpa);
    }

    public static void main(String[] args){
        var student1=new Student("Amy",101,9.5);
        var student2=new Student("Clementine",102,8.7);
        var student3=new Student("Iwan",103,9.2);

        student1.printDetails();
        student2.printDetails();
        student3.printDetails();
        System.out.println(student1.name+" is top student: "+student1.isTopStudent());
        student2.updateGpa(9.1);
        System.out.println(student2.name+" is top student: "+student2.isTopStudent());
        student3.updateGpa(8.5);
        System.out.println(student3.name+" is top student: "+student3.isTopStudent());
    }
}

