public abstract class Payment{
   protected double amount;
   protected String currency;

   public Payment(double amount,String currency){
    this.amount=amount;
    this.currency=currency;
   }
public abstract boolean process();
public abstract String getType();
public final void execute(){
    System.out.println("Processing...");
    boolean a=process();
    System.out.println(a?"PAYMENT IS SUCCESSFUL":"PAYMENT FAILED");
   }
   public static void main(String[] args){
    Payment p1=new CreditCardPayment(20000, "inr", "5676788190735762");
    p1.getType();
    p1.execute();
    Payment p2=new UpiPayment(200000,"dollar","gdvhgstdw6777772");
    p2.getType();
    p2.execute();
    Payment p3=new CashPayment(50000,"kwd");
    p3.getType();
    p3.execute();
   }
}
class CreditCardPayment extends Payment{
    private String cardNumber;
    public CreditCardPayment(double amount,String currency,String cardNumber){
        super(amount, currency);
        this.cardNumber=cardNumber;
    }
    @Override
    public boolean process(){
        System.out.println("the payment done with the card ending in "+cardNumber.substring(cardNumber.length()-4)+" is");
        return amount<100000;
    }
    @Override 
    public String getType(){
        return "Credit Card";
    }
}
class UpiPayment extends Payment{
    private String upiId;
    public UpiPayment(double amount,String currency,String upiId){
        super(amount, currency);
        this.upiId=upiId;
    }
    @Override
    public boolean process(){
        boolean c=amount<100000;
        System.out.println("the payment done with upi ID "+upiId+(c?" is successful":" failed, as it excess the limit"));
        return c;
    }
    @Override 
    public String getType(){
        return "UPI";
    }}
class CashPayment extends Payment{
    public CashPayment(double amount,String currency){
        super(amount, currency);
    }
    @Override
    public boolean process(){
        boolean c=amount<100000;
        System.out.println(c?"PAYMENT SUCCESSFUL":"PAYMENT FAILED");
        return c;
    }
    @Override 
    public String getType(){
        return "Cash";
    }}