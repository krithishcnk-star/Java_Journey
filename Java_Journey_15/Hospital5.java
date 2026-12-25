
abstract class Patient {

    final int patientId;
    String patientName;

    Patient(int id, String name) {
        patientId = id;
        patientName = name;
    }

    abstract double calculateCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Treatment Charge: Rs." + calculateCharge());
    }
}

class Inpatient extends Patient {

    int daysAdmitted;
    double dailyCharge;

    Inpatient(int id, String name, int days, double charge) {
        super(id, name);
        daysAdmitted = days;
        dailyCharge = charge;
    }

    double calculateCharge() {
        return daysAdmitted * dailyCharge;
    }
}

class Outpatient extends Patient {

    double consultationFee;

    Outpatient(int id, String name, double fee) {
        super(id, name);
        consultationFee = fee;
    }

    double calculateCharge() {
        return consultationFee;
    }
}

public class Hospital5 {
    public static void main(String[] args) {

        Inpatient p1 = new Inpatient(101, "Arun", 3, 2000);

        Outpatient p2 = new Outpatient(102, "Priya", 500);

        System.out.println("INPATIENT RECORD");
        p1.displayRecord();

        System.out.println("\nOUTPATIENT RECORD");
        p2.displayRecord();
    }
}
