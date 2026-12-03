import java.util.Scanner;

class MainThree {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 0; i <= n; i++) {
            System.out.print("1/" + (int)Math.pow(x, i));

            if (i < n) {
                System.out.print(" + ");
            }
        }
    }
}