import java.util.Scanner;

class MainTwo {
    int x, n;

    MainTwo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        x = sc.nextInt();

        System.out.print("Enter n: ");
        n = sc.nextInt();
    }

    void display() {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * x;
            System.out.print(result + " ");
        }
    }
    public static void main(String args[]) {
        MainTwo obj = new MainTwo();
        obj.display();
    }
}