
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

class PetrolCar extends Vehicle {

    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    public double calculateMileage() {
        return 18.5;
    }

    public void displayVehicleDetails() {
        System.out.println("Petrol Car - Uses petrol");
    }
}

class ElectricCar extends Vehicle {

    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    public double calculateMileage() {
        return 6.5;
    }

    public void displayVehicleDetails() {
        System.out.println("Electric Car - Uses electric power");
    }
}

class HybridCar extends Vehicle {

    public void startEngine() {
        System.out.println("Petrol engine and electric motor activated");
    }

    public double calculateMileage() {
        return 25.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Hybrid Car - Uses petrol and electric power");
    }
}

public class App {

    public static void main(String[] args) {

        Vehicle obj;

        obj = new PetrolCar();

        obj.startEngine();
        System.out.println("Mileage: " + obj.calculateMileage() + " km/litre");
        obj.displayVehicleDetails();
        obj.serviceVehicle();

        System.out.println();

        obj = new ElectricCar();

        obj.startEngine();
        System.out.println("Mileage: " + obj.calculateMileage() + " km/kWh");
        obj.displayVehicleDetails();
        obj.serviceVehicle();

        System.out.println();

        obj = new HybridCar();

        obj.startEngine();
        System.out.println("Mileage: " + obj.calculateMileage() + " km/litre (equivalent)");
        obj.displayVehicleDetails();
        obj.serviceVehicle();
    }
}
