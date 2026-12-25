
abstract class Payment {

    final int transactionId;
    double amount;

    Payment(int id, double amt) {
        transactionId = id;
        amount = amt;
    }

    void validateTransaction() {
        System.out.println("Transaction Validated");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: Rs." + amount);
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(int id, double amt) {
        super(id, amt);
    }

    void processPayment() {
        System.out.println("Processing Credit Card Payment");
        System.out.println("Payment Successful using Credit Card");
    }
}

class UPI extends Payment {

    UPI(int id, double amt) {
        super(id, amt);
    }

    void processPayment() {
        System.out.println("Processing UPI Payment");
        System.out.println("Payment Successful using UPI");
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amt) {
        super(id, amt);
    }

    void processPayment() {
        System.out.println("Processing Net Banking Payment");
        System.out.println("Payment Successful using Net Banking");
    }
}

public class ECommerce6 {
    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 5000);
        UPI u = new UPI(102, 2000);
        NetBanking n = new NetBanking(103, 3000);

        System.out.println("CREDIT CARD PAYMENT");
        c.validateTransaction();
        c.processPayment();

        System.out.println("\nUPI PAYMENT");
        u.validateTransaction();
        u.processPayment();

        System.out.println("\nNET BANKING PAYMENT");
        n.validateTransaction();
        n.processPayment();
    }
}
