abstract class Animal {

    void display() {
        System.out.println("This is an animal");
    }
}

class Dog extends Animal {
}

public class AbstractC {
    public static void main(String[] args) {

        Dog obj = new Dog();

        obj.display();
    }
}