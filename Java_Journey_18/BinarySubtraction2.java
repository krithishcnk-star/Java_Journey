class BinarySubtraction2 {
    public static void main(String[] args) {

        int a = 1101;
        int b = 0101;

        // Find 1's complement
        int ones = 0;
        int position = 1;

        while (b > 0) {
            int bit = b % 10;

            if (bit == 0) {
                ones = ones + position;
            }

            position = position * 10;
            b = b / 10;
        }

        // Find 2's complement
        int twos = ones + 1;

        // Add first binary number and 2's complement
        int carry = 0;
        int result = 0;
        position = 1;

        while (a > 0 || twos > 0 || carry > 0) {

            int bit1 = a % 10;
            int bit2 = twos % 10;

            int sum = bit1 + bit2 + carry;

            result = result + (sum % 2) * position;
            carry = sum / 2;

            position = position * 10;

            a = a / 10;
            twos = twos / 10;
        }

        // Discard final carry
        result = result % position;

        System.out.println("Binary Subtraction: " + result);
    }
}