
abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRentalAmount(int days);
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRentalAmount(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRentalAmount(int days) {
        return (rentalRate * days) + 100;
    }
}

public class Rental4 {
    public static void main(String[] args) {

        Car c1 = new Car("TN01AB1234", 2000);

        System.out.println("Car Details");
        System.out.println("Registration Number: " + c1.registrationNumber);
        System.out.println("Rental Rate: " + c1.rentalRate);
        System.out.println("Total Rental Amount: " +
                c1.calculateRentalAmount(2));

        System.out.println();

        Bike b1 = new Bike("TN30CD5678", 500);

        System.out.println("Bike Details");
        System.out.println("Registration Number: " + b1.registrationNumber);
        System.out.println("Rental Rate: " + b1.rentalRate);
        System.out.println("Total Rental Amount: " +
                b1.calculateRentalAmount(2));
    }
}
