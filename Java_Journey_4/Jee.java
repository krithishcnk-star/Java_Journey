
import java.util.Scanner;

public class Jee {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of visits: ");
        int n = sc.nextInt();

        System.out.print("Enter the ranks: ");

        int previous = sc.nextInt();
        int count = 0;

        for (int i = 1; i < n; i++) {
0
            int rank = sc.nextInt();

            if (rank < previous) {
                count++;
                previous = rank;
            }
        }

        System.out.println("Number of ranks cut: " + count);

        sc.close();
    }
}
