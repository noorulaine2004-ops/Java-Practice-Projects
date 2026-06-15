import java.util.ArrayList;
import java.util.List;

public class ImmutableInvoiceSystem {
    public static void main(String[] args) {
                Invoice invoice1 = new Invoice("INV-1001","John Doe",
                List.of(
                        new LineItem("Laptop", 1, 75000),
                        new LineItem("Wireless Mouse", 2, 1200)),
                0.18,"INR");
        invoice1 = invoice1.addItem(new LineItem("Keyboard", 1, 2500));

        Invoice invoice2 = new Invoice("INV-1002","Acme Corp",
                List.of(
                        new LineItem("Monitor", 3, 15000),
                        new LineItem("HDMI Cable", 5, 500)),
                0.10,"USD");
        invoice2 = invoice2.addItem(new LineItem("Docking Station", 2, 4000)).withTaxRate(0.12).withCurrency("EUR");

        System.out.println(invoice1.formatted());
        System.out.println();
        System.out.println(invoice2.formatted());
    }
}

record LineItem(String description, int quantity, double unitPrice) {
    public LineItem {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Unit price must be greater than 0");
        }
    }

    public double subtotal() {
        return quantity * unitPrice;
    }
}

record Invoice(String invoiceId,String customerName,List<LineItem> items,double taxRate,String currency) {
    public Invoice {
        if (invoiceId == null || invoiceId.isBlank()) {
            throw new IllegalArgumentException("Invoice ID cannot be blank");
        }
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be blank");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Invoice must contain at least one item");
        }
        if (taxRate < 0 || taxRate > 1) {
            throw new IllegalArgumentException("Tax rate must be between 0 and 1");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Currency cannot be blank");
        }

        items = List.copyOf(items);
    }

    public double subtotal() {
        return items.stream().mapToDouble(LineItem::subtotal).sum();
    }

    public double taxAmount() {
        return subtotal() * taxRate;
    }

    public double total() {
        return subtotal() + taxAmount();
    }

    public Invoice withTaxRate(double newTaxRate) {
        return new Invoice(invoiceId,customerName,items,newTaxRate,currency);
    }

    public Invoice withCurrency(String newCurrency) {
        return new Invoice(invoiceId,customerName,items,taxRate,newCurrency);
    }

    public Invoice addItem(LineItem item) {
        List<LineItem> updatedItems =new ArrayList<>(items);
        updatedItems.add(item);
        return new Invoice(invoiceId,customerName,updatedItems,taxRate,currency);
    }

    public String formatted() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("              INVOICE\n");
        sb.append("========================================\n");
        sb.append("Invoice ID : ").append(invoiceId).append("\n");
        sb.append("Customer   : ").append(customerName).append("\n");
        sb.append("Currency   : ").append(currency).append("\n\n");
        sb.append(String.format("%-20s %5s %12s %12s%n","Description","Qty","Unit Price","Subtotal"));
        sb.append("-".repeat(55)).append("\n");
        items.forEach(item ->sb.append(String.format("%-20s %5d %12.2f %12.2f%n",item.description(),item.quantity(),item.unitPrice(),item.subtotal())));
        sb.append("-".repeat(55)).append("\n");
        sb.append(String.format("Subtotal : %.2f %s%n",subtotal(),currency));
        sb.append(String.format("Tax (%.2f%%): %.2f %s%n",taxRate * 100,taxAmount(),currency));
        sb.append(String.format("TOTAL    : %.2f %s%n",total(),currency));
        sb.append("========================================");
        return sb.toString();
    }
}