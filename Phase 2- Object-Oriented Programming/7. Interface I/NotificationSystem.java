interface Notifiable{
    void sendNotification(String message);
        String getChannel();
    default void notifyWithLog(String msg) {
        System.out.println("[LOG] Sending via " + getChannel() + ": " + msg);
        sendNotification(msg);
    }
}
class EmailNotifier implements Notifiable {
    private String email;
    public EmailNotifier(String email) { this.email = email; }
    @Override 
    public String getChannel() { return "Email"; }
    @Override 
    public void sendNotification(String msg) {
        System.out.println("  Email to " + email + ": " + msg);
    }
}
class SmsNotifier implements Notifiable {
    private String phone;
    public SmsNotifier(String phone) { this.phone = phone; }
    @Override 
    public String getChannel() { return "SMS"; }
    @Override 
    public void sendNotification(String msg) {
        System.out.println("  SMS to " + phone + ": " + msg);
    }
}
class PushNotifier implements Notifiable {
    private String phone;
    public PushNotifier(String phone) { this.phone = phone; }
    @Override
    public String getChannel() { return "Push"; }
    @Override 
    public void sendNotification(String msg) {
        System.out.println("  Push to " + phone + ": " + msg);
    }
}
public class NotificationSystem {
    public static void main(String[] args) {
        Notifiable[] notifiers = {
            new EmailNotifier("gvbnkfjvhcm"),
            new SmsNotifier("789876525"),
            new PushNotifier("546765456")
        };
        for (Notifiable n : notifiers){
            n.notifyWithLog("Your order has been shipped!");
        }
    }
}
