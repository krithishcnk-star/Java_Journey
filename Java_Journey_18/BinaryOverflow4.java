import java.util.Scanner;

class BinaryOverflow4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        System.out.print("Enter bit size: ");
        int size = sc.nextInt();

        int carry = 0;
        String result = "";

        // Perform binary addition
        for (int i = size - 1; i >= 0; i--) {

            int bit1 = a.charAt(i) - '0';
            int bit2 = b.charAt(i) - '0';

            int sum = bit1 + bit2 + carry;

            result = (sum % 2) + result;

            carry = sum / 2;
        }

        System.out.println("Binary Addition: " + result);

        // Check overflow
        if (carry == 1) {
            System.out.println("Overflow Occurred");
        } else {
            System.out.println("No Overflow");
        }
    }
}