import java.util.Scanner;

class BinaryParity3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int num = sc.nextInt();

        int temp = num;
        int binary = 0;
        int position = 1;
        int count = 0;

        // Convert decimal to binary
        while (temp > 0) {

            int remainder = temp % 2;

            binary = binary + remainder * position;

            if (remainder == 1) {
                count++;
            }

            position = position * 10;
            temp = temp / 2;
        }

        System.out.println("Binary equivalent: " + binary);
        System.out.println("Number of 1s: " + count);

        // Check even or odd
        if (count % 2 == 0) {
            System.out.println("Even Parity");
        } else {
            System.out.println("Odd Parity");
        }
    }
}