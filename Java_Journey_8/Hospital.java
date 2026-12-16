
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println();
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {

        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculateSalary() {
        return salary + (fee * patients);
    }
}

class Nurse extends Staff {
    String shift;
    int ward;

    Nurse(int id, String name, double salary,
          String shift, int ward) {

        super(id, name, salary);
        this.shift = shift;
        this.ward = ward;
    }

    double calculateSalary() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }
        return salary;
    }
}

class Technician extends Staff {
    String lab;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int certifications) {

        super(id, name, salary);
        this.lab = lab;
        this.certifications = certifications;
    }

    double calculateSalary() {
        return salary + (certifications * 1000);
    }
}

class Hospital {
    public static void main(String args[]) {

        Staff staff[] = {
            new Doctor(101, "Arun", 50000, "Cardiology", 500, 20),
            new Nurse(102, "Priya", 25000, "Night", 5),
            new Technician(103, "Kumar", 30000, "Blood Lab", 2)
        };

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staff) {
            s.display();
        }
    }
}
