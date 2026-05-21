public enum TrafficLightSimulator{
    RED(20,"STOP"),
    YELLOW(10,"WAIT"),
    GREEN(30,"GO");

    private int duration;
    private String instruction;

    TrafficLightSimulator (int duration,String instruction){
        this.duration=duration;
        this.instruction=instruction;  
    }
    public TrafficLightSimulator next(){
        return switch(this){
            case RED->YELLOW;
            case YELLOW->GREEN;
            case GREEN->RED;
    };
} 
public static void main(String[] args){
    var tl=TrafficLightSimulator.GREEN;
    for (int i=0;i<6;i++){
        System.out.printf("%s light is enabled for %d seconds indicates %s%n",tl,tl.duration,tl.instruction);
        tl=tl.next();
    }
}
}