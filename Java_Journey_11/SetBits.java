
import java.util.Scanner;

class SetBits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {
            int num = i;
            int bits = 0;

            while (num > 0) {
                if (num % 2 == 1) {
                    bits++;
                }
                num = num / 2;
            }

            if (bits == k) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
