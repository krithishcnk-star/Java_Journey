
class Vehicle {

    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    // Static method to compare two vehicle categories
    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    // Static method to display total vehicle count
    static void displayCount() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN30AB1234", "Car");
        Vehicle v2 = new Vehicle("TN30CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN30EF9012", "Car");
        Vehicle v4 = new Vehicle("TN30GH3456", "Bus");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        Vehicle.displayCount();

        System.out.println();

        if (Vehicle.compareCategory(v1, v3)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Both vehicles belong to different categories.");
        }

        if (Vehicle.compareCategory(v1, v2)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Both vehicles belong to different categories.");
        }
    }
}
