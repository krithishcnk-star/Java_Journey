class Animal{
    void eat()
    {
        System.out.println("This animal can eat");
    }
}
    class Dog extends Animal{
        void bark()
        {
            System.out.println("Barks");
        }
    }
class Main{
        public static void main(String[] args) {
            Dog d1 = new Dog();
            d1.bark();
            d1.eat();
        }
    }
