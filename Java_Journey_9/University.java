
class Institution {
    String name, location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution is constructed");
    }

    void close() {
        System.out.println("Institution is cleaned up");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {

        super(name, location);

        this.university = university;
        this.departments = departments;

        System.out.println("College is constructed");
    }

    void close() {
        System.out.println("College is cleaned up");
        super.close();
    }
}

class Department extends College {
    String deptName, hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department is constructed");
    }

    void close() {
        System.out.println("Department is cleaned up");
        super.close();
    }
}

class University {
    public static void main(String args[]) {

        Department d = new Department(
            "HICET", "Coimbatore",
            "Anna University", 10,
            "Information Technology", "Dr. Kumar"
        );

        System.out.println("\nObject cleanup:");

        d.close();
    }
}
