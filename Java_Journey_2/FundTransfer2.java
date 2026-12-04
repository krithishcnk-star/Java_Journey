
class FundTransfer2 {

    double balance = 50000;

    // 1. NEFT Constructor
    FundTransfer2(long accountNo, double amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("NEFT Transfer Successful");
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Constructor
    FundTransfer2(String upiId, double amount) {

        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum Limit is Rs.1 Lakh");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("UPI Transfer Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS Constructor
    FundTransfer2(long accountNo, double amount, boolean isImmediate) {

        if (isImmediate) {

            double fee = 5 + (amount * 0.80);

            if (amount + fee <= balance) {
                balance -= (amount + fee);

                System.out.println("IMPS Transfer Successful");
                System.out.println("Transaction Fee: " + fee);
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient Balance");
            }

        } else {
            System.out.println("Normal Transfer (NEFT)");
            if (amount <= balance) {
                balance -= amount;
                System.out.println("NEFT Transfer Successful");
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient Balance");
            }
        }
    }

    // 4. Mobile Wallet Constructor
    FundTransfer2(String mobileNo, int amount) {

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String args[]) {

        FundTransfer2 obj1 = new FundTransfer2(123456789L, 5000.0);

        FundTransfer2 obj2 = new FundTransfer2("abinaya@upi", 2000.0);

        FundTransfer2 obj3 = new FundTransfer2(123456789L, 3000.0, true);

        FundTransfer2 obj4 = new FundTransfer2("9876543210", 1000);
    }
}
