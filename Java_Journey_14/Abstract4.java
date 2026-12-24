abstract class Animal {

    public void eat() {
        System.out.println("Public method");
    }

    private void sleep() {
        System.out.println("Private method");
    }

    protected void sound() {
        System.out.println("Protected method");
    }

    void display() {
        System.out.println("Default method");
    }
}

class Dog extends Animal {
}

public class Abstract4 {
    public static void main(String[] args) {

        Dog obj = new Dog();

        obj.eat();
        obj.sound();
        obj.display();
    }
}