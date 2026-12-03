import java.util.Scanner;

class Binary {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary: ");
        String b = sc.nextLine();

        int num1 = Integer.parseInt(a, 2);
        int num2 = Integer.parseInt(b, 2);

        int sum = num1 + num2;

        String octal = Integer.toOctalString(sum);

        System.out.println("Octal: " + octal);
    }
}