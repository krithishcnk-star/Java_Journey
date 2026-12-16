class Animal{
    void eat(){
        System.out.println("This animal eats");
    }
}
class Dog extends Animal{
    void bark()
    {
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal{
    void meow()
    {
        System.out.println("Cat can meow");
    }
}
class Hierachical{
    public static void main(String args[])
    {
        Cat p1 = new Cat();
        Dog p2 = new Dog();
        p1.meow();
        p2.bark();
    }
}