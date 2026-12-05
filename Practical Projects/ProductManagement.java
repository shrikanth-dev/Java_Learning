class Product {
    String productName;
    String productId;
    Double price;
    int quantity;

    Product() {
        this("unknown", "not Provided", 0.0, 0);
    }

    Product(String productName,String productId,Double price,int quantity) {
        this.productName = productName;
        this.productId = productId;
        this.price = price;
        this.quantity = quantity;
    }

    void displayProductDetails() {
        System.out.println("========Product Details=======");
        System.out.println("ProcuctName: "+productName);
        System.out.println("ProductId: "+productId);
        System.out.println("ProductPrice: "+price);
        System.out.println("Product Quantity: "+quantity);
    }

    Double calculateTotalPrice() {
        return price * quantity;
    }
}

public class ProductManagement {
    public static void main(String[] args) {

    Product product1 = new Product();
    Product product2 = new Product("watch Men", "WM110", 999.0,5);
    Product product3 = new Product("smart Watch", "SW121", 3400.0, 6);

    product1.displayProductDetails();
    product2.displayProductDetails();
    product3.displayProductDetails();


    Double TotalnventoryValue = product1.calculateTotalPrice() + product2.calculateTotalPrice();

    System.out.println("TotalnventoryValue: "+TotalnventoryValue);

    }
}
