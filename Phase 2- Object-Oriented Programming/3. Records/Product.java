public record Product(int id, String name, double price, boolean inStock) {
    public Product {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");}}
    public Product withDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100.");        }
        double discountedPrice = price*(1-percent/100);
        return new Product(id, name, discountedPrice, inStock);    }
    public String label(){
        return "["+ id + "]" + name + " - Rs." + price;    }
    public static void main(String[] args) {
        Product p1 = new Product(1, "Books",4000, true);
        Product p2 = new Product(2, "Fruits", 2000, true);
        Product p3 = new Product(3, "Chocolates", 6000, true);
        for (Product product : new Product[]{p1, p2, p3}) {
            System.out.println(product.label());        }
        Product p1Discounted = p1.withDiscount(10);
        System.out.println(p1Discounted.label());
    }
}