import java.util.*;
import java.util.stream.*;

public class ProductService{
    record Product(int id,String name,double price,String category,OptionalDouble rating) {}

        private final List<Product> products;
        public ProductService(List<Product> products) {
            this.products = products;
        }

        public Optional<Product> findById(int id) {
            return products.stream().filter(p -> p.id() == id).findFirst();
        }

        public Optional<Product> findCheapestInCategory(String category) {
            return products.stream().filter(p -> p.category().equalsIgnoreCase(category)).min(Comparator.comparingDouble(Product::price));
        }

        public Optional<Product> findHighestRated() {
            return products.stream().filter(p -> p.rating().isPresent()).max(Comparator.comparingDouble(p -> p.rating().getAsDouble()));
        }

        public String getProductName(int id) {
            return findById(id).map(Product::name).orElse("Unknown Product");
        }

        public double getProductPrice(int id) {
            return findById(id).map(Product::price).orElse(0.0);
        }

        public Optional<Double> getAverageRating(String category) {
            var rating = products.stream().filter(p -> p.category().equalsIgnoreCase(category)).map(Product::rating).filter(OptionalDouble::isPresent).mapToDouble(OptionalDouble::getAsDouble).average();
            return rating.isPresent()? Optional.of(rating.getAsDouble()): Optional.empty();
        }

    public static void main(String[] args) {
        List<Product> products = List.of(
                new Product(1, "Laptop", 65000, "Electronics", OptionalDouble.of(4.7)),
                new Product(2, "Mouse", 800, "Electronics", OptionalDouble.of(4.2)),
                new Product(3, "Keyboard", 1500, "Electronics", OptionalDouble.empty()),
                new Product(4, "Midnight library", 600, "Books", OptionalDouble.of(4.8)),
                new Product(5, "Nightingale", 550, "Books", OptionalDouble.of(4.5)),
                new Product(6, "Notebook", 100, "Books", OptionalDouble.empty()),
                new Product(7, "T-Shirt", 700, "Clothing", OptionalDouble.of(4.1)),
                new Product(8, "Jeans", 1200, "Clothing", OptionalDouble.empty()),
                new Product(9, "Jacket", 2500, "Clothing", OptionalDouble.of(4.6)),
                new Product(10, "Headphones", 2500, "Electronics", OptionalDouble.of(4.9))
        );

        ProductService service = new ProductService(products);
        System.out.println("Find Product ID 4:");
        service.findById(4).ifPresentOrElse(System.out::println,() -> System.out.println("Product not found"));

        System.out.println("\nCheapest Product in Electronics:");
        service.findCheapestInCategory("Electronics").ifPresent(System.out::println);

        System.out.println("\nHighest Rated Product:");
        service.findHighestRated().ifPresent(System.out::println);
        System.out.println("\nProduct Name (ID 2): "+ service.getProductName(2));
        System.out.println("Product Name (ID 99): "+ service.getProductName(99));
        System.out.println("\nProduct Price (ID 1): "+ service.getProductPrice(1));
        System.out.println("Product Price (ID 99): "+ service.getProductPrice(99));

        System.out.println("\nAverage Rating (Electronics): "+ service.getAverageRating("Electronics").orElse(null));
        System.out.println("Average Rating (Books): "+ service.getAverageRating("Books").orElse(null));
        System.out.println("Average Rating (Furniture): "+ service.getAverageRating("Furniture").orElse(null));
    }
}