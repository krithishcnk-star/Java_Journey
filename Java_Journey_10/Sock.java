
import java.util.Scanner;

class Sock {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int ar[] = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int pairs = 0;

        for (int i = 0; i < n; i++) {
            if (ar[i] != -1) {
                for (int j = i + 1; j < n; j++) {
                    if (ar[i] == ar[j]) {
                        pairs++;
                        ar[i] = -1;
                        ar[j] = -1;
                        break;
                    }
                }
            }
        }

        System.out.println(pairs);

        sc.close();
    }
}
