public class Employee{
    protected String name;
    protected int id;    
    protected double baseSalary;

    public Employee(String name, int id, double baseSalary) {
        this.name = name;        
        this.id = id;        
        this.baseSalary = baseSalary;
    }   
    public double calculatePay(){        
        return baseSalary;    
    }
    public String getRole(){        
        return "Employee";    
    }
    public static void main(String[] args){
       Employee e1 = new Employee("Gokul",101,40000);
        System.out.println("Role of "+e1.name+" is " +e1.getRole()+ " and the salary is "+e1.calculatePay());
       Manager m1 = new Manager("Akhil",201,50000,12);
        System.out.println("Role of "+m1.name+" is " +m1.getRole()+ " and the salary is "+m1.calculatePay());
       Contractor c1 = new Contractor("Pranav",301,75000,15,1000);
        System.out.println("Role of "+c1.name+" is " +c1.getRole()+ " and the salary is "+c1.calculatePay());
       Intern i1 = new Intern ("Karthik",401,30000);
        System.out.println("Role of "+i1.name+" is " +i1.getRole()+ " and the salary is "+i1.calculatePay());    
    }
}

    class Manager extends Employee{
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

    class Contractor extends Employee{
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

    class Intern extends Employee{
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
    