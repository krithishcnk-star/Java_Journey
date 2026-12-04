
class Student {

    // Three Data Members
    private int rollNo = 101;
    String name = "Abinaya";
    public double mark = 95.5;

    // Three Data Methods
    private void displayRollNo() {
        System.out.println("Roll Number: " + rollNo);
    }

    void displayName() {
        System.out.println("Name: " + name);
    }

    public void displayMark() {
        System.out.println("Mark: " + mark);
    }

    public static void main(String args[]) {

        Student obj = new Student();

        obj.displayRollNo();
        obj.displayName();
        obj.displayMark();
    }
}

