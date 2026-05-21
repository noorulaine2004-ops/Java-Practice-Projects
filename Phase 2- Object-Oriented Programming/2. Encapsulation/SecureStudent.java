public class SecureStudent{
    private String name;
    private int rollNumber;
    private double gpa;
    public SecureStudent(String name,int rollNumber,double gpa){
        this.name=name;
        this.rollNumber=rollNumber;
        this.gpa=gpa;}
    public void getprintDetails(){
        System.out.printf("Name: %-17s Roll NUmber: %-10d Gpa: %-10.2f\n",name,rollNumber,gpa);}
    public boolean getisTopStudent(){
        return gpa>=9.0;}
    public void setGpa(double newGpa){
        if(newGpa<0.0 || newGpa>10.0){
          throw new IllegalArgumentException("Invalid GPA value. GPA must be between 0.0 and 10.0.");}
        gpa=newGpa;
        System.out.println(name+"'s GPA updated to: "+gpa);}
    public void setName(String Name){
        if(Name==null || Name.trim().isEmpty()){
          throw new IllegalArgumentException("Invalid name. Name cannot be null or empty."); }
        name=Name; }
    public static void main(String[] args){
        var student1=new SecureStudent("Amy",101,9.5);
        var student2=new SecureStudent("Clementine",102,8.7);
        var student3=new SecureStudent("Iwan",103,9.2);
        student1.getprintDetails();
        student2.getprintDetails();
        student3.getprintDetails();
        System.out.println(student1.name+" is top student: "+student1.getisTopStudent());
        try{
            student2.setGpa(11.1);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(student2.name+" is top student: "+student2.getisTopStudent());
        student3.setGpa(8.5);
        System.out.println(student3.name+" is top student: "+student3.getisTopStudent());
    }}
