
import java.util.Scanner;

class Monitor {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int prev = Integer.MAX_VALUE;
        int count = 0;

        for (int i = 0; i < n; i++) {
            int rank = sc.nextInt();

            if (rank < prev) {
                count++;
                prev = rank;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
