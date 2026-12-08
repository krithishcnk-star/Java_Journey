
import java.util.Scanner;

public class LeftRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size and rotations: ");
        int n = sc.nextInt();
        int d = sc.nextInt();

        int a[] = new int[n];

        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Array after left rotation:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[(i + d) % n] + " ");
        }
    }
}
