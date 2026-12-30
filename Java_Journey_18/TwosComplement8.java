import java.util.Scanner;

class TwosComplement8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.next();

        int ones = 0;
        int position = 1;

        // Find 1's complement
        for (int i = binary.length() - 1; i >= 0; i--) {

            int bit = binary.charAt(i) - '0';

            if (bit == 0) {
                ones = ones + position;
            }

            position = position * 10;
        }

        // Find 2's complement
        int twos = ones + 1;

        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);

        // Verify by adding original and 2's complement
        int a = Integer.parseInt(binary);
        int b = twos;

        int carry = 0;
        int result = 0;
        position = 1;

        while (a > 0 || b > 0 || carry > 0) {

            int bit1 = a % 10;
            int bit2 = b % 10;

            int sum = bit1 + bit2 + carry;

            result = result + (sum % 2) * position;

            carry = sum / 2;

            position = position * 10;

            a = a / 10;
            b = b / 10;
        }

        // Discard final carry
        result = result % position;

        System.out.println("Verification Result: " + result);

        if (result == 0) {
            System.out.println("2's Complement Verified Successfully");
        } else {
            System.out.println("Verification Failed");
        }
    }
}