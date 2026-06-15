import java.util.stream.*;
 
public class TemplateEngine {
     static String generateInvoiceTemplate(String customerName, String invoiceId,double total, String date) {
        return """
                ╔══════════════════════════════════════════════╗
                ║                   INVOICE                    ║
                ╠══════════════════════════════════════════════╣
                ║  Invoice ID : %-30s ║
                ║  Date       : %-30s ║
                ║  Customer   : %-30s ║
                ╠══════════════════════════════════════════════╣
                ║  TOTAL DUE  : Rs.%-27.2f ║
                ╚══════════════════════════════════════════════╝
                """.formatted(invoiceId, date, customerName, total);
    }
 
    static String generateEmailTemplate(String recipient, String subject,String body, String sender) {
        return """
                To:      %s
                Subject: %s
                ──────────────────────────────────────
                Dear %s,
                %s 
                Best regards,
                %s
                """.formatted(recipient, subject, recipient, body, sender);
    }
 
    static String generateHtmlCard(String title, String description,
                                    String imageUrl, String buttonText) {
        return """
                <div class=\"card\">
                  <img src=\"%s\" alt=\"%s\" />
                  <div class=\"card-body\">
                    <h2>%s</h2>
                    <p>%s</p>
                    <a href=\"#\" class=\"btn\">%s</a>
                  </div>
                </div>
                """.formatted(imageUrl, title, title, description, buttonText);
    }
 
    static String generateSqlReport(String table, String[] cols, String condition) {
        String colList = java.util.Arrays.stream(cols)
            .collect(Collectors.joining(",\n       "));
        return """
                SELECT %s
                FROM   %s
                WHERE  %s
                ORDER  BY 1;
                """.formatted(colList, table, condition);
    }
 
    public static void main(String[] args) {
        System.out.println(generateInvoiceTemplate("Ali", "INV-2024-001", 75000.00, "2026-01-23"));
        System.out.println(generateEmailTemplate("ali@example.com", "Order Shipped","Your order #12345 has been shipped and will arrive in 3-5 business days.","Support Team"));
        System.out.println(generateHtmlCard("Java 21", "The latest LTS release of Java.","java.png", "Learn More"));
        System.out.println(generateSqlReport("employees",
            new String[]{"id", "name", "salary", "department"},
            "salary > 70000"));
    }
}
