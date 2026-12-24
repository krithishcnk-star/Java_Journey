
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance of Rs.5000 required");
        }
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance = balance - amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            System.out.println("Senior citizen withdrawal successful");
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
        return balance;
    }
}

public class Bank {
    public static void main(String[] args) {

        BankAccount obj;

        obj = new SavingsAccount(101, 10000);
        System.out.println("Savings Balance: " + obj.withdraw(4000));

        System.out.println();

        obj = new CurrentAccount(102, 20000);
        System.out.println("Current Balance: " + obj.withdraw(50000));

        System.out.println();

        obj = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Balance: " + obj.withdraw(12000));
    }
}
