class Product {
    private String productName;
    private int productId;
    private double price;
    private int quantity;

    public Product(String productName, int productId, Double price, int quantity) {
        this.productId = productId;
        setProductName(productName);
        setQuantity(quantity);
        setPrice(price);
    }

    public String getName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName != null && !productName.trim().isEmpty()) {
            this.productName = productName;
        } else {
            System.out.println("Invalid product Name");
        }
    }

    public int getProductId() {
        return productId;
    }

    public double getPrice() {
        return price;
    }

    private boolean isValidPrice(double price) {
        return price >= 0;
    }

    public void setPrice(double price) {
        if (isValidPrice(price)) {
            this.price = price;
        } else {
            System.out.println("Price cannot be Negative");
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Quantity cannot be Negative");
        }
    }

    public double calculateTotalValue() {
        return price * quantity;
    }

    public void applyDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        } 
        price = price - (price * percentage / 100);
    }

    public  void displayProductDetails() {
        System.out.println("\n ===== Product Details =====");

        System.out.println("Product Name: "+ productName);
        System.out.println("Product Id: "+ productId);
        System.out.println("Product price: "+ price);
        System.out.println("Product Quantity: "+ quantity);
        System.out.println("Total Value: Rs. " + calculateTotalValue());
        System.out.println("----------------------------------------------");
    }
}



public class ProductInventory {
   public static void main(String[] args) {
    Product product1 = new Product("macBook", 1101, 120000.0, 8);
    Product product2 = new Product("smartWatch", 1102, 10000.0, 12);
    Product product3 = new Product("smartLaptopBag", 1103, 2500.0, 12);

    product3.displayProductDetails();

    product1.setPrice(125000.0);
    product2.setQuantity(15);

    product1.displayProductDetails();
    product2.displayProductDetails();

    product2.applyDiscount(10);
    product2.displayProductDetails();

    double totalInventoryValue = product1.calculateTotalValue() + product2.calculateTotalValue() + product3.calculateTotalValue();

    System.out.println("=========== PRODUCT INVENTORY ===========");
    System.out.println("Total Inventory Value: Rs. "+ totalInventoryValue);

   } 
}
