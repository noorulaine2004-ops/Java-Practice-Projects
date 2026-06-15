public class PaymentSystem { 
    sealed interface PaymentMethod permits CreditCard, UpiPayment, NetBanking, Cash {}
    
    record CreditCard(String cardNumber, String expiryDate, String network) implements PaymentMethod {
        public CreditCard {
            if (cardNumber == null || !cardNumber.matches("\\d{16}"))
                throw new IllegalArgumentException("Card number must be 16 digits");
            if (expiryDate == null || expiryDate.isBlank())
                throw new IllegalArgumentException("Expiry date required");
        }
    }
 
    record UpiPayment(String upiId) implements PaymentMethod {
        public UpiPayment {
            if (upiId == null || !upiId.contains("@"))
                throw new IllegalArgumentException("UPI ID must contain '@'");
        }
    }
 
    record NetBanking(String bankName, String accountLast4) implements PaymentMethod {
        public NetBanking {
            if (accountLast4 == null || accountLast4.length() != 4)
                throw new IllegalArgumentException("accountLast4 must be exactly 4 digits");
        }
    }
 
    record Cash() implements PaymentMethod {}
     static String getDisplayName(PaymentMethod method) {
        return switch (method) {
            case CreditCard  c -> c.network() + " card ending in " + c.cardNumber().substring(12);
            case UpiPayment  u -> "UPI: " + u.upiId();
            case NetBanking  n -> n.bankName() + " account ..." + n.accountLast4();
            case Cash        _ -> "Cash payment";
        };
    }
 
    static double getProcessingFee(PaymentMethod method, double amount) {
        return switch (method) {
            case CreditCard  _ -> amount * 0.02;
            case UpiPayment  _ -> 0.0;
            case NetBanking  _ -> amount * 0.005;
            case Cash        _ -> 0.0;
        };
    }
 
    static boolean requiresOnlineVerification(PaymentMethod method) {
        return switch (method) {
            case CreditCard  _ -> true;
            case UpiPayment  _ -> false;
            case NetBanking  _ -> true;
            case Cash        _ -> false;
        };
    }
 
    public static void main(String[] args) {
        PaymentMethod[] methods = {
            new CreditCard("1234567890123456", "12/27", "Visa"),
            new UpiPayment("user@oksbi"),
            new NetBanking("Federal Bank", "3456"),
            new Cash()
        };
        double amount = 5000.0;
        System.out.printf("%-35s | Fee: %6.2f | Online: %s%n","Payment Method", 0.0, "Verify");
        System.out.println("-".repeat(65));
        for (PaymentMethod m : methods)
            System.out.printf("%-35s | Fee: %6.2f | Online: %s%n",getDisplayName(m),getProcessingFee(m, amount),requiresOnlineVerification(m));
    }
}
