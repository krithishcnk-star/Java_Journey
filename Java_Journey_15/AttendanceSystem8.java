
abstract class Employee {

    int employeeId;
    String employeeName;
    int absentDays;

    final int policyCode = 1001;

    Employee(int id, String name, int days) {
        employeeId = id;
        employeeName = name;
        absentDays = days;
    }

    void recordAttendance() {
        System.out.println("Attendance Recorded");
        System.out.println("Absent Days: " + absentDays);
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Salary Deduction: Rs." + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    double dailySalary;

    PermanentEmployee(int id, String name, int days, double salary) {
        super(id, name, days);
        dailySalary = salary;
    }

    double calculateDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {

    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name, days);
        dailyWage = wage;
    }

    double calculateDeduction() {
        return absentDays * dailyWage;
    }
}

public class AttendanceSystem8 {
    public static void main(String[] args) {

        PermanentEmployee p =
            new PermanentEmployee(101, "Arun", 2, 1000);

        ContractEmployee c =
            new ContractEmployee(102, "Priya", 3, 500);

        System.out.println("PERMANENT EMPLOYEE");
        p.recordAttendance();
        p.generateReport();

        System.out.println("\nCONTRACT EMPLOYEE");
        c.recordAttendance();
        c.generateReport();
    }
}
