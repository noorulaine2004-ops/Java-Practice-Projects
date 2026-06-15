import java.util.*;

public class ProductCatalog {
    record Product(String name, double price, String category, boolean inStock) {}
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product("Phone", 79999, "Electronics", true),
                new Product("Headphones", 5200, "Electronics", false),
                new Product("Speaker", 12500, "Electronics", true),
                new Product("Laptop", 180000, "Electronics", true),
                new Product("T-Shirt", 1400, "Clothing", true),
                new Product("Jeans", 2600, "Clothing", true),
                new Product("Jacket", 3500, "Clothing", false),
                new Product("Rice", 500, "Food", true),
                new Product("Chocolate", 900, "Food", false),
                new Product("Bread", 200, "Food", true)
        );

        
        System.out.println("1. Electronics products sorted by price:");
        products.stream().filter(p -> p.category().equals("Electronics")).sorted(Comparator.comparingDouble(Product::price)).forEach(p -> System.out.printf("   %-15s Rs.%.0f%n", p.name(), p.price()));

        System.out.println("\n2. In-stock products priced between 500 and 5000:");
        products.stream().filter(Product::inStock).filter(p -> p.price() >= 500 && p.price() <= 5000).forEach(p -> System.out.printf("   %-15s Rs.%.0f%n", p.name(), p.price()));

        System.out.println("\n3. Out-of-stock product names (uppercase):");
        products.stream()
                .filter(p -> !p.inStock()).map(Product::name).map(String::toUpperCase).sorted().forEach(System.out::println);

        System.out.println("\n4. Prices after 20% discount:");
        products.stream().map(p -> String.format("%s -> %.2f",p.name(),p.price() * 0.8)).forEach(System.out::println);
       
        System.out.println("\n5. Unique categories:");
        products.stream().map(Product::category).distinct().sorted().forEach(System.out::println);
    }
}