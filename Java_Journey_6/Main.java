import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        int temp = Math.abs(num);
        int count = 0;
        int sum = 0;
        int reverse = 0;

        int n = temp;

        if (n == 0) {
            count = 1;
        }

        while (n > 0) {
            int digit = n % 10;

            count++;
            sum = sum + digit;
            reverse = reverse * 10 + digit;

            n = n / 10;
        }

        System.out.println("Number of Digits: " + count);
        System.out.println("Sum of Digits: " + sum);

        boolean prime = num > 1;

        for (int i = 2; i <= num / i && prime; i++) {
            if (num % i == 0) {
                prime = false;
            }
        }

        if (prime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }

        if (temp == reverse) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }

        sc.close();
    }
}