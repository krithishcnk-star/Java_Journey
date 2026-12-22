
class Employee {

    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Employee(String name, double salary) {

        this.employeeId = nextId;
        this.name = name;
        this.salary = salary;

        nextId++;
        count++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    static void displayCount() {
        System.out.println("Total Employees: " + count);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Ravi", 30000);
        Employee e3 = new Employee("Priya", 35000);
        Employee e4 = new Employee("Kumar", 28000);
        Employee e5 = new Employee("Divya", 40000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayCount();
    }
}
