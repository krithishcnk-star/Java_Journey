
import java.util.Scanner;

public class Corona {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int N = sc.nextInt();

        int arr[] = new int[N];

        System.out.print("Enter the array elements: ");

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter number of spikes: ");
        int n = sc.nextInt();

        System.out.println("Final array:");

        for (int i = 0; i < N; i++) {
            arr[i] = arr[i] >> n;
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
