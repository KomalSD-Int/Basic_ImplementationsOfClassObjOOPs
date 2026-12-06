//public class App {
//
//
//
//    public static void main(String[] args) {
//        System.out.println("Hello World!");
//        Demo d =new Demo(1026, "Nike Jacket", 7098.5);
//        d.displayDetails();
//    }
//}
//
//class Demo {
//    int productId;
//    String productName;
//    double price;
//
//    Demo(int prodId, String prodName, double Price){
//        this.productId = prodId;
//        this.productName = prodName;
//        this.price=Price;
//    }
//
//    public void displayDetails(){
//        System.out.println("Product Id =" +productId);
//        System.out.println("Product Name =" +productName);
//        System.out.println("Product price =" +price);
//    }
//}

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Using 'Product' instead of 'Demo'
        Product product = new Product(1026, "Nike Jacket", 7098.5);
        product.displayDetails();

        // Demonstrating encapsulation protection (trying to set an invalid price)
        System.out.println("\n--- Testing Validation ---");
        product.setPrice(-500.0); // Will trigger validation error message
    }
}

class Product {
    // 1. ENCAPSULATION: Fields are marked 'private' so they are hidden and protected
    private int productId;
    private String productName;
    private double price;

    // Constructor with built-in validation (Edge Case Handling)
    public Product(int productId, String productName, double price) {
        setProductId(productId);
        setProductName(productName);
        setPrice(price);
    }

    // 2. GETTERS AND SETTERS (Controlled access with validation)

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        if (productId <= 0) {
            System.out.println("Error: Product ID must be positive.");
            return;
        }
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            System.out.println("Error: Product name cannot be null or empty.");
            return;
        }
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
             // Reject the bad value
        }
        this.price = price;
    }

    // Display method with clean, professional formatting
    public void displayDetails() {
        System.out.println("Product Id    = " + productId);
        System.out.println("Product Name  = " + productName);
        System.out.println("Product price = " + price);
    }
}


