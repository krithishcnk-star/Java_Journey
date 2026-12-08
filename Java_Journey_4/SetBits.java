
import java.util.Scanner;

public class SetBits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n and k: ");
        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {

            if (Integer.bitCount(i) == k) {
                count++;
            }
        }

        System.out.println("Number of numbers: " + count);

        sc.close();
    }
}
