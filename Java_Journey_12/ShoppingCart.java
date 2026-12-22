
class ShoppingCart {

    String customerName;
    int productCount;

    static int totalProducts = 0;

    ShoppingCart(String customerName) {
        this.customerName = customerName;
        this.productCount = 0;
    }

    void addProduct(int quantity) {
        productCount += quantity;
        totalProducts += quantity;
    }

    void displayCart() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + productCount);
        System.out.println();
    }

    static void displayTotalProducts() {
        System.out.println("Overall Products Added: " + totalProducts);
    }

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Ravi");
        ShoppingCart c3 = new ShoppingCart("Priya");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        ShoppingCart.displayTotalProducts();
    }
}
