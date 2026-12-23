
class ProductDetails {
    int productId;
    String name;
    double price;

    static double tax;

    static {
        tax = 18.0;
        System.out.println("Inventory Management System Loaded");
        System.out.println("Initial Tax: " + tax + "%");
        System.out.println();
    }

    ProductDetails(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void changeTax(double newTax) {
        tax = newTax;
        System.out.println("Tax Revised to: " + tax + "%");
    }

    static double calculateFinalPrice(double price) {
        return price + (price * tax / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: " + price);
        System.out.println("Final Price: " + calculateFinalPrice(price));
        System.out.println();
    }
}

public class Product {
    public static void main(String[] args) {

        ProductDetails p1 = new ProductDetails(101, "Laptop", 50000);
        ProductDetails p2 = new ProductDetails(102, "Mobile", 20000);
        ProductDetails p3 = new ProductDetails(103, "Headphone", 2000);

        System.out.println("Before Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        ProductDetails.changeTax(12.0);

        System.out.println("\nAfter Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Price without Object: "
                + ProductDetails.calculateFinalPrice(1000));
    }
}
