import java.util.*;
import java.util.stream.*;

class Product {
    private String name;
    private String category;
    private double price;

    public Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Product [Name=" + name + ", Category=" + category + ", Price=" + price + "]";
    }
}

public class ProductStreamDemo {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", "Electronics", 800),
            new Product("Phone", "Electronics", 600),
            new Product("Shirt", "Clothing", 40),
            new Product("Shoes", "Clothing", 80),
            new Product("Headphones", "Electronics", 150)
        );

        // Filter Electronics products and sort by price descending
        List<Product> electronics = products.stream()
            .filter(p -> p.getCategory().equalsIgnoreCase("Electronics"))
            .sorted(Comparator.comparing(Product::getPrice).reversed())
            .collect(Collectors.toList());

        System.out.println("Electronics sorted by price (high to low):");
        electronics.forEach(System.out::println);

        // Calculate average price of all products
        double avgPrice = products.stream()
            .mapToDouble(Product::getPrice)
            .average()
            .orElse(0.0);

        System.out.println("Average price of all products: " + avgPrice);
    }
}
