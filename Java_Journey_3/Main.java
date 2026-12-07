import java.util.Scanner;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 numbers:");

        // Getting input
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        // Printing output
        System.out.println("Array elements are:");

        for (int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }
    }
}