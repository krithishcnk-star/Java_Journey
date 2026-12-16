class A{
    int one = 1;
}
class B extends A{
    int two = 2;
}
class C extends B{
    int three = 3;
}
public class Marks{
    public static void main(String[] args) {
        C m = new C();
        System.out.println(m.three);
        System.out.println(m.one);
        System.out.println(m.two);
    }
}