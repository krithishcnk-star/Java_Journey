class Employee {
    int empId;
    String empName;

    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    protected double calculateSalary() {
        return 0;
    }

    void display() {
        System.out.println("ID: " + empId + ", Name: " + empName
                + ", Salary: " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    double basic;

    PermanentEmployee(int id, String name, double basic) {
        super(id, name);
        this.basic = basic;
    }

    @Override
    protected double calculateSalary() {
        double hra = basic * 0.20;
        double da = basic * 0.10;
        return basic + hra + da;
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);
        this.workingDays = days;
        this.dailyWage = wage;
    }

    @Override
    public double calculateSalary() {   // protected -> public (allowed)
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e;

        e = new PermanentEmployee(101, "Aarthi", 30000);
        e.display();     // 30000 + 6000 + 3000 = 39000

        e = new ContractEmployee(102, "Ravi", 25, 800);
        e.display();     // 25 * 800 = 20000

        e = new Intern(103, "Kumar");
        e.display();     // 12000
    }
}