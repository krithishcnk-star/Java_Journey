
class Vehicle {
    String regNo;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle Default Constructor");
        regNo = "Not Assigned";
        brand = "Not Assigned";
        rentPerDay = 0;
    }

    // Parameterized constructor
    Vehicle(String regNo, String brand, double rentPerDay) {
        System.out.println("Vehicle Parameterized Constructor");
        this.regNo = regNo;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
        
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");
        this.regNo = v.regNo;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car Default Constructor");
        seats = 0;
        ac = false;
    }

    // Parameterized constructor
    Car(String regNo, String brand, double rent,
        int seats, boolean ac) {

        super(regNo, brand, rent);
        System.out.println("Car Parameterized Constructor");
        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor");
        this.seats = c.seats;
        this.ac = c.ac;
    }

    // Calculate rent
    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

class VehicleRental {
    public static void main(String[] args) {

        // Fully specified car
        System.out.println("\nFull Details:");
        Car c1 = new Car("TN01AB1234", "Honda", 1000, 5, true);
        c1.display(5);

        // Placeholder car
        System.out.println("\nPlaceholder Car:");
        Car c2 = new Car();
        c2.display(5);

        // Clone existing car
        System.out.println("\nCopied Car:");
        Car c3 = new Car(c1);
        c3.display(5);
    }
}
