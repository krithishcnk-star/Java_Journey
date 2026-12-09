
public class IfElse {
    public static void main(String[] args) {

        int a = 12;
        int b = 20;
        int c = 15;

        if (a > b && a > c) {
            System.out.println("A is greatest");
        } 
        else if (b > a && b > c) {
            System.out.println("B is greatest");
        } 
        else {
            System.out.println("C is greatest");
        }

        System.out.println("Program executed...");
    }
}
