public class Product {
    private String id;
    private String name;
    private double price;
    private double discount;

    // Constructor to initialize all Fields
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // gets
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    // Calculate price after discount
    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }

    // Calculate final price with 5% VAT
    public double finalPrice() {
        double priceAfterDiscount = priceAfterDiscount();
        return priceAfterDiscount + (priceAfterDiscount * 0.05);
    }

    // Display product
    public void displayDetails() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: $" + price);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Price After Discount: $" + priceAfterDiscount());
        System.out.println("Final Price with 5% VAT: $" + finalPrice());
        System.out.println("================================");
    }

    // Main method
    public static void main(String[] args) {
        Product p1 = new Product("P1", "henna", 50, 5);
        Product p2 = new Product("P2", "Abaya", 120, 5);
        Product p3 = new Product("P2", "Hijaab", 20, 2);

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
    }
}
