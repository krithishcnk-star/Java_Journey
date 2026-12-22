
class ElectricityBill {

    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    ElectricityBill(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    // Static method to change electricity rate
    static void changeRate(double rate) {
        pricePerUnit = rate;
    }

    // Calculate bill for a consumer
    void calculateBill() {
        double bill = units * pricePerUnit;

        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + bill);
        System.out.println();
    }

    // Calculate bill without creating an object
    static double calculateBillForUnits(double units) {
        return units * pricePerUnit;
    }

    public static void main(String[] args) {

        ElectricityBill c1 = new ElectricityBill(101, 100);
        ElectricityBill c2 = new ElectricityBill(102, 200);
        ElectricityBill c3 = new ElectricityBill(103, 300);

        System.out.println("Initial Rate: Rs." + pricePerUnit);

        System.out.println("\nBills at Initial Rate:");
        c1.calculateBill();
        c2.calculateBill();
        c3.calculateBill();

        // Change common electricity rate
        changeRate(7.00);

        System.out.println("Updated Rate: Rs." + pricePerUnit);

        System.out.println("\nBills at Updated Rate:");
        c1.calculateBill();
        c2.calculateBill();
        c3.calculateBill();

        // Calculate bill without creating consumer object
        System.out.println("Bill for 150 units: Rs."
                + ElectricityBill.calculateBillForUnits(150));
    }
}
