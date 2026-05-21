public class Payroll{
    protected String name;
    protected int id;    
    protected double baseSalary;
    protected Payroll[] employees=new Payroll[50];
    protected int count;

    public Payroll(String name, int id, double baseSalary) {
        this.name = name;        
        this.id = id;        
        this.baseSalary = baseSalary;
    }   

    public void addEmployee(Payroll e){
        if (count<employees.length)
            employees[count++]=e;
    }
    public double totalPayroll(){
        double c=0;
        for(int i=0;i<count;i++){
            
            c+=employees[i].calculatePay();
        }
        System.out.println("The total payroll is Rs."+c);
        return c;
    }
    public void printPayslips(){
        for(int i=0;i<count;i++){
            System.out.println("Role of "+employees[i].name+" is " +employees[i].getRole()+ " and the salary is "+employees[i].calculatePay());
        }
    }
    public double calculatePay(){        
        return baseSalary;    
    }
    public String getRole(){        
        return "Employee";    
    }
    public Payroll highestPaid(){
        Payroll highest=employees[0];
        for(int i=1;i<count;i++){
           if(employees[i].calculatePay()>highest.calculatePay())
            highest=employees[i];
        } System.out.println(highest.name+" has the highest pay");
        return highest;
    }
    public static void main(String[] args){
       var p=new Payroll("",0,0);
       p.addEmployee(new Payroll("Gokul",101,40000));
       p.addEmployee(new Manager("Akhil",201,50000,12));
       p.addEmployee(new Contractor("Pranav",301,75000,15,1000));
       p.addEmployee(new Intern ("Karthik",401,30000));
       p.printPayslips();
       p.totalPayroll();
       p.highestPaid();
    }
}

    class Manager extends Payroll{
        private int teamSize;
        public Manager(String name, int id, double baseSalary, int teamSize) {
            super(name, id, baseSalary);
            this.teamSize = teamSize;        
        }
        @Override        
        public double calculatePay() {            
            return baseSalary*1.2;        
        }
        @Override        
        public String getRole(){            
            return "Manager";       
        }    
    }

    class Contractor extends Payroll{
        private int hoursWorked;
        private double hourlyRate;
        public Contractor(String name, int id, double baseSalary, int hoursWorked, double hourlyRate) {
            super(name, id, baseSalary);
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;        
        }
        @Override        
        public double calculatePay() {            
            return hoursWorked*hourlyRate;        
        }
        @Override        
        public String getRole(){            
            return "Contractor";       
        }    
    }

    class Intern extends Payroll{
        public Intern(String name, int id, double baseSalary) {
            super(name, id, baseSalary);        
        }
        @Override        
        public double calculatePay() {            
            return baseSalary*0.5;        
        }
        @Override        
        public String getRole(){            
            return "Intern";        
        }    
    }
    