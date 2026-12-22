
class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    void calculateInterest() {
        double interest = (balance * interestRate) / 100;

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + interest);
        System.out.println();
    }

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        BankAccount a3 = new BankAccount(103, 30000);

        System.out.println("Initial Interest Rate: " + interestRate + "%");

        System.out.println("\nInterest at 6%:");
        a1.calculateInterest();
        a2.calculateInterest();
        a3.calculateInterest();

        // Changing common interest rate
        changeInterestRate(8.0);

        System.out.println("Updated Interest Rate: " + interestRate + "%");

        System.out.println("\nInterest at 8%:");
        a1.calculateInterest();
        a2.calculateInterest();
        a3.calculateInterest();
    }
}
