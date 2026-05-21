public class TemperatureSensor{
    private double temperature;
    private char unit='C';
    
    public TemperatureSensor(double temp){
    setTemperature(temp, 'C');
}

    public double getTemperature(){
        return temperature;
    }
    public char getUnit(){
        return unit;
    }
    public double getInCelsius(double temp,char unit){
        if(unit=='C'){
            return temp;
        }else if(unit=='F'){
            double a=(temp-32)*5/9;
            return a;
        }
        throw new IllegalArgumentException("Invalid unit. Please use 'C' for Celsius or 'F' for Fahrenheit.");
    }
    public void setTemperature(double temp,char unit){
        double temp1 = getInCelsius(temp, unit);
        if(temp1<-273.15||temp1>1000){
            throw new IllegalArgumentException("Temperature cannot be below absolute zero or above 1000 degree");
        }
        temperature=temp1;
        this.unit='C';
        System.out.println("Temperature updated to "+temp+" degree "+unit+" which is equivalent to "+temperature+" degree "+this.unit);
    }
    public static void main(String[] args){
        TemperatureSensor temp = new TemperatureSensor(25.0);
        System.out.println("Current Temperature: "+temp.getTemperature()+" degree C");
        temp.setTemperature(30.0, 'F');
    }
}