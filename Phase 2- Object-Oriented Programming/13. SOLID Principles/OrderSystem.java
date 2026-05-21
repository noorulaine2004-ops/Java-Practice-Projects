interface DiscountStrategy {
    double applyDiscount(double price);
}
class VipDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.7;
    }
}
class MemberDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.9;
    }
}
class RegularDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price;
    }
}
class OrderValidator {
    public void validate(double price) {
        if (price <= 0) {
            throw new RuntimeException("Bad price");
        }
    }
}
interface OrderRepository {
    void saveOrder(String type,double price,String email);
}
class MySqlOrderRepository implements OrderRepository {public void saveOrder(String type,double price,String email) {
        System.out.println("INSERT INTO orders VALUES ( "+type+" , "+price+" , "+email+" ) ");
    }
}
interface EmailService {
    void sendEmail(String email);
}
class SmtpEmailService implements EmailService {
        public void sendEmail(String email) {
            System.out.println("Sending email to: " + email);
    }
}
public class OrderSystem {
    private DiscountStrategy discount;
    private OrderValidator validator;
    private OrderRepository repository;
    private EmailService emailService;
    
    public OrderSystem(OrderValidator validator,OrderRepository repository,EmailService emailService) {
        this.validator = validator;
        this.repository = repository;
        this.emailService = emailService;
    }
    public void processOrder(String type,double price,String email) {
        validator.validate(price);
        if (type.equalsIgnoreCase("vip")) {
            discount = new VipDiscount();
        }
        else if (type.equalsIgnoreCase("member")) {
            discount = new MemberDiscount();
        }
        else {
            discount = new RegularDiscount();
        }
        double finalPrice =discount.applyDiscount(price);
        repository.saveOrder(type,finalPrice,email);
        emailService.sendEmail(email);
        System.out.println("Final price: " + finalPrice);
    }
    public static void main(String[] args) {
        OrderValidator validator =new OrderValidator();
        OrderRepository repository =new MySqlOrderRepository();
        EmailService emailService =new SmtpEmailService();
        OrderSystem system =new OrderSystem(validator,repository,emailService);
        system.processOrder("vip",1000,"user@gmail.com");
    }
}