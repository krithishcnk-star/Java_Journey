class A{
    void display(){
        System.out.println("In A");
    }
}
class B extends A{
    void display(){
        System.out.println("In B");
      }
}
class Main{
    public static void main(String[] args) {
        A obj = new B();
        obj.display();
    }
}