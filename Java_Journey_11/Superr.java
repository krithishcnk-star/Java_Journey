class Person{
    String name;
    Person(String name)
    {
        this.name=name;
    }
}
class Employee extends Person{
    Employee (String name)
    {
        super(name);
    }
}
public class Superr{
    public static void main(String[] args) {
        Employee e1 = new Employee("Jhon");
System.out.println(e1.name);
    }
}