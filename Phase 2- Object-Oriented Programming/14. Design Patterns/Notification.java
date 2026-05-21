@FunctionalInterface
interface NotificationStrategy{
    void notify(String recipient, String messsage);
}
class EmailStrategy implements NotificationStrategy{
    @Override
    public void notify(String recipient, String message){
        System.out.println("SENDING EMAIL TO:"+recipient+"\nMESSAGE"+message);
    }
}
class SmsStrategy implements NotificationStrategy{
    @Override
    public void notify(String recipient, String message){
        System.out.println("SENDING SMS TO:"+recipient+"\nMESSAGE"+message);
    }
}
class WhatsAppStrategy implements NotificationStrategy{
    @Override
    public void notify(String recipient, String message){
        System.out.println("SENDING WHATSAPP MESSAGE TO:"+recipient+"\nMESSAGE"+message);
    }
}
class NotificationFactory{
    public static NotificationStrategy createStrategy(String strategy){
        return switch (strategy.toLowerCase()){
            case "email" ->  new EmailStrategy();
            case "sms" ->  new SmsStrategy();
            case "whatsapp" ->  new WhatsAppStrategy();
            default -> throw new IllegalArgumentException("Illegal strategy. try again!!");
        };
    }
}
class NotificationService{
    private NotificationStrategy strategy;
    public NotificationService(NotificationStrategy strategy){
        this.strategy=strategy;
    }
    public void setStrategy(NotificationStrategy strategy){
        this.strategy=strategy;
    }
    public void send(String recipient, String message){
        strategy.notify(recipient,message);
    }
}
public class Notification{
    public static void main(String[] args){
        String message="Good to connect with you!!";
         System.out.println();
        NotificationStrategy emailStrategy= NotificationFactory.createStrategy("email");
        NotificationService service= new NotificationService(emailStrategy);
        service.send("user@gmail.com", message);
        System.out.println();
        NotificationStrategy smsStrategy= NotificationFactory.createStrategy("sms");
        service.setStrategy(smsStrategy);
        service.send("1234567890", message);
        System.out.println();
        NotificationStrategy whatsappStrategy= NotificationFactory.createStrategy("whatsapp");
        service.setStrategy(whatsappStrategy);
        service.send("1234567890", message);
        System.out.println();
    }
}