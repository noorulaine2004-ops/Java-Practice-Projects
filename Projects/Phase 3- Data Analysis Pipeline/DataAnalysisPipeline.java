import java.util.*;
import java.util.stream.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
 
public class DataAnalysisPipeline { 
    record Sale(String id, String product, String category, String salesperson,double amount, int quantity, LocalDate date) {}
    record MonthlySummary(Month month, int year, long count,double totalRevenue, double avgOrderValue) {}
    record SalespersonStats(String name, long deals, double totalRevenue,double avgDeal, Optional<Sale> bestDeal) {}
 
     private static List<Sale> generateSalesData() {
        return List.of(
            new Sale("S001","Laptop Pro",      "Electronics","Arjun", 75000, 2, LocalDate.of(2024,1,5)),
            new Sale("S002","Wireless Mouse",  "Electronics","Priya",  1500,10, LocalDate.of(2024,1,12)),
            new Sale("S003","Office Chair",    "Furniture",  "Ravi",  12000, 3, LocalDate.of(2024,1,18)),
            new Sale("S004","Standing Desk",   "Furniture",  "Arjun", 25000, 1, LocalDate.of(2024,2,3)),
            new Sale("S005","Monitor 27\"",     "Electronics","Meera", 22000, 4, LocalDate.of(2024,2,14)),
            new Sale("S006","Keyboard Mech",   "Electronics","Priya",  4500, 8, LocalDate.of(2024,2,20)),
            new Sale("S007","Bookshelf",       "Furniture",  "Kiran",  8000, 2, LocalDate.of(2024,3,7)),
            new Sale("S008","Laptop Pro",      "Electronics","Ravi",  75000, 3, LocalDate.of(2024,3,15)),
            new Sale("S009","Desk Lamp",       "Furniture",  "Arjun",  1800, 5, LocalDate.of(2024,3,22)),
            new Sale("S010","Headphones",      "Electronics","Meera",  4500, 6, LocalDate.of(2024,4,2)),
            new Sale("S011","Ergonomic Chair", "Furniture",  "Priya", 15000, 2, LocalDate.of(2024,4,10)),
            new Sale("S012","USB-C Hub",       "Electronics","Kiran",  2200,12, LocalDate.of(2024,4,18)),
            new Sale("S013","Laptop Pro",      "Electronics","Priya", 75000, 1, LocalDate.of(2024,5,3)),
            new Sale("S014","Filing Cabinet",  "Furniture",  "Ravi",   6500, 4, LocalDate.of(2024,5,11)),
            new Sale("S015","Webcam HD",       "Electronics","Arjun",  3500, 7, LocalDate.of(2024,5,20)),
            new Sale("S016","Whiteboard",      "Furniture",  "Meera",  4200, 3, LocalDate.of(2024,6,5)),
            new Sale("S017","Gaming Chair",    "Furniture",  "Kiran", 18000, 2, LocalDate.of(2024,6,14)),
            new Sale("S018","Monitor 32\"",     "Electronics","Priya", 35000, 2, LocalDate.of(2024,6,22))
        );
    }
 
    static double totalRevenue(List<Sale> sales) {
        return sales.stream().mapToDouble(Sale::amount).sum();
    }
 
    static Map<String, Double> revenueByCategory(List<Sale> sales) {
        return sales.stream().collect(Collectors.groupingBy(Sale::category,Collectors.summingDouble(Sale::amount)));
    }
 
    static List<MonthlySummary> monthlySummaries(List<Sale> sales) {
        return sales.stream().collect(Collectors.groupingBy(s -> s.date().getMonth())).entrySet().stream().map(e -> {
                var month = e.getKey();
                var list  = e.getValue();
                double total = list.stream().mapToDouble(Sale::amount).sum();
                return new MonthlySummary(month, 2024, list.size(), total, total / list.size());
            }).sorted(Comparator.comparing(ms -> ms.month().getValue())).toList();
    }
 
    static List<SalespersonStats> salespersonStats(List<Sale> sales) {
        return sales.stream().collect(Collectors.groupingBy(Sale::salesperson)).entrySet().stream().map(e -> {
                var name = e.getKey();
                var list = e.getValue();
                long   deals   = list.size();
                double revenue = list.stream().mapToDouble(Sale::amount).sum();
                double avg     = revenue / deals;
                Optional<Sale> best = list.stream().max(Comparator.comparingDouble(Sale::amount));
                return new SalespersonStats(name, deals, revenue, avg, best);
            }).sorted(Comparator.comparingDouble(SalespersonStats::totalRevenue).reversed()).toList();
    }
 
    static Optional<Sale> biggestSale(List<Sale> sales) {
        return sales.stream().max(Comparator.comparingDouble(Sale::amount));
    }
 
    static Map<String, Long> topProducts(List<Sale> sales) {
        return sales.stream()
            .collect(Collectors.groupingBy(Sale::product, Collectors.counting()));
    }
 
    static void printReport(List<Sale> sales) {
        var categoryRevenue = revenueByCategory(sales);
        var monthly         = monthlySummaries(sales);
        var salespeople     = salespersonStats(sales);
        var topProducts2    = topProducts(sales);
        var biggest         = biggestSale(sales);
        System.out.println("\n\n");
        System.out.println("""
                        SALES DATA ANALYSIS REPORT - 2024           
               """);
 
        System.out.printf("%n  OVERVIEW%n");
        System.out.println("  " + "=".repeat(50));
        System.out.printf("  Total Transactions : %d%n", sales.size());
        System.out.printf("  Total Revenue      : Rs.%.0f%n", totalRevenue(sales));
        System.out.printf("  Average Order Value: Rs.%.0f%n", totalRevenue(sales) / sales.size());
 
        System.out.printf("%n  REVENUE BY CATEGORY%n");
        System.out.println("  " + "=".repeat(50));
        categoryRevenue.entrySet().stream().sorted(Map.Entry.<String,Double>comparingByValue().reversed()).forEach(e -> System.out.printf("  %-15s  Rs.%9.0f%n", e.getKey(), e.getValue()));
 
        System.out.printf("%n  MONTHLY SUMMARY%n");
        System.out.println("  " + "=".repeat(50));
        System.out.printf("  %-12s  %6s  %12s  %12s%n", "Month", "Deals", "Revenue", "Avg Order");
        monthly.forEach(ms -> System.out.printf("  %-12s  %6d  Rs.%9.0f  Rs.%9.0f%n",ms.month(), ms.count(), ms.totalRevenue(), ms.avgOrderValue()));
 
        System.out.printf("%n  SALESPERSON LEADERBOARD%n");
        System.out.println("  " + "=".repeat(50));
        System.out.printf("  %-10s  %6s  %12s  %12s  %-20s%n","Name", "Deals", "Revenue", "Avg Deal", "Best Sale");
        salespeople.forEach(sp -> {
            String bestName = sp.bestDeal().map(Sale::product).orElse("N/A");
            System.out.printf("  %-10s  %6d  Rs.%9.0f  Rs.%9.0f  %s%n",sp.name(), sp.deals(), sp.totalRevenue(), sp.avgDeal(), bestName);
        });
 
        System.out.printf("%n  TOP PRODUCTS (by order count)%n");
        System.out.println("  " + "=".repeat(50));
        topProducts2.entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed()).forEach(e -> System.out.printf("  %-25s  %d orders%n", e.getKey(), e.getValue()));
 
        System.out.printf("%n  BIGGEST SINGLE SALE%n");
        System.out.println("  " + "=".repeat(50));
        biggest.ifPresent(s -> System.out.printf("  %s by %s on %s for Rs.%.0f%n",s.product(), s.salesperson(),s.date().format(DateTimeFormatter.ofPattern("dd MM yyyy")),s.amount()));
    }
 
   public static void main(String[] args) {
        var sales = generateSalesData();
        printReport(sales);
    }
}
