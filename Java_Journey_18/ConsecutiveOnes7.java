import java.util.Scanner;

class ConsecutiveOnes7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int num = sc.nextInt();

        int temp = num;
        int binary = 0;
        int position = 1;

        // Variables for counting consecutive 1s
        int count = 0;
        int max = 0;

        // Convert decimal to binary
        while (temp > 0) {

            int remainder = temp % 2;

            binary = binary + remainder * position;

            // Count consecutive 1s
            if (remainder == 1) {
                count++;

                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }

            position = position * 10;
            temp = temp / 2;
        }

        System.out.println("Binary equivalent: " + binary);
        System.out.println("Maximum consecutive 1s: " + max);
    }
}