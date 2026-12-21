
import java.util.Scanner;

class Virus {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int v[] = new int[N];

        for (int i = 0; i < N; i++) {
            v[i] = sc.nextInt();
        }

        int n = sc.nextInt();

        for (int i = 0; i < N; i++) {
            v[i] = v[i] >> n;
            System.out.print(v[i] + " ");
        }

        sc.close();
    }
}
