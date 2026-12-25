
abstract class Employee {
    final int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    TeachingStaff(int employeeId, String name) {
        super(employeeId, name);
    }

    @Override
    double calculateSalary() {
        return 30000 + 5000;
    }
}

class AdministrativeStaff extends Employee {

    AdministrativeStaff(int employeeId, String name) {
        super(employeeId, name);
    }

    @Override
    double calculateSalary() {
        return 25000 + 3000;
    }
}

public class University1 {
    public static void main(String[] args) {

        TeachingStaff t1 = new TeachingStaff(101, "Ravi");
        AdministrativeStaff a1 =
            new AdministrativeStaff(201, "Kumar");

        System.out.println("Teaching Staff Details");
        t1.displayDetails();

        System.out.println();

        System.out.println("Administrative Staff Details");
        a1.displayDetails();
    }
}
