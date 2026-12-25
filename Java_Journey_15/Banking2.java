
abstract class BankAccount {

    final long accountNumber;
    final int minimumBalance = 1000;
    double balance;

    BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    double overdraftLimit = 5000;

    CurrentAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= -overdraftLimit) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class Banking2 {
    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(101, 10000);

        System.out.println("Savings Account");
        s1.deposit(2000);
        s1.withdraw(9500);
        s1.displayBalance();

        System.out.println();

        CurrentAccount c1 = new CurrentAccount(201, 10000);

        System.out.println("Current Account");
        c1.deposit(2000);
        c1.withdraw(12000);
        c1.displayBalance();
    }
}
