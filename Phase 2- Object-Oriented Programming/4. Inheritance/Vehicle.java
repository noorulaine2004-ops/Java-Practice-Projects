public class Vehicle{
    protected String make;
    protected String model;
    int year;
    double fuelLevel;
    public Vehicle(String make,String model,int year,double fuelLevel) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = fuelLevel;
    }
   public void refuel(double litres) {
        fuelLevel += litres;
        System.out.println("Refueled " + litres + " liters.\t Current fuel level is " + fuelLevel + " liters.");
    } 
    public void describe() {
        System.out.println(year + " " + make + " " + model);
    }
    public void startEngine(){
        if(fuelLevel > 0){
            System.out.println("Vroom!");
        } else {
            System.out.println(" Fuel level is empty ");
        }
    }
    public static void main(String[] args) {
        Car car = new Car("Bentley", "GT", 2020, 4);
        car.describe();
        car.refuel(50);
        car.startEngine();
        
        Truck truck = new Truck("Tata", "Signa", 2019, 2);
        truck.describe();
        truck.refuel(100);
        truck.startEngine();
        
        ElectricCar electricCar = new ElectricCar("Tesla", "Model X", 2021, 4, 100);
        electricCar.describe();
        electricCar.refuel(50);
        electricCar.charge(25);
        electricCar.startEngine();
    }
}
    class Car extends Vehicle {
        private int doors;
        public Car(String make, String model, int year, int doors) {
            super(make, model, year, 0);
            this.doors = doors;
        }
        @Override
        public void startEngine() {
            if(fuelLevel > 0){
                System.out.println("Click!");
            } else {
                System.out.println("Car fuel level is empty");
            }
        }
    }
    class Truck extends Vehicle {
        private double payloadTons;
        public Truck(String make, String model, int year, double payloadTons) {
            super(make, model, year, 0);
            this.payloadTons = payloadTons;
        }
      public void loadCargo(double tons) {
           if(tons > payloadTons) {
                System.out.println("Cargo is fully loaded with " + payloadTons + " tons");
            } else {
                System.out.println("Cargo is loaded with " + tons + " tons");
            }            
        }
    }
    class ElectricCar extends Car {
       private double batteryKwh;
       public ElectricCar(String make, String model, int year, int doors, double batteryKwh) {
            super(make, model, year, doors);
            this.batteryKwh = batteryKwh;
        }
        public void charge(double kwh) {
            batteryKwh += kwh;
            System.out.println("Charged battery level is " + batteryKwh + " kWh");
        }
        @Override
        public void refuel(double litres){
            System.out.println("Electric cars use battery ");
        }
    }
    