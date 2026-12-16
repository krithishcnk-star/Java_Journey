class Person{
    String name;
    void display()
    {
        System.out.println("Abinaya");
    }
}
class Student extends Person{
    public static void main(String args[])
    {
        Student s = new Student();
        s.display();
    }
}