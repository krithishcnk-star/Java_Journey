
import java.util.Scanner;

public class Momentum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of particles: ");
        int n = sc.nextInt();

        int total = 0;

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter mass and velocity of particle " + i + ": ");

            int m = sc.nextInt();
            int v = sc.nextInt();

            total = total + (m * v);
        }

        System.out.println("Total Momentum: " + total);

        sc.close();
    }
}
