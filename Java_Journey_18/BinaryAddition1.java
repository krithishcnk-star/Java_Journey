class BinaryAddition1 {
    public static void main(String[] args) {

        int a = 1011;
        int b = 1101;

        int carry = 0;
        int result = 0;
        int position = 1;

        while (a > 0 || b > 0 || carry > 0) {

            int bit1 = a % 10;
            int bit2 = b % 10;

            int sum = bit1 + bit2 + carry;

            int remainder = sum % 2;
            carry = sum / 2;

            result = result + remainder * position;

            position = position * 10;

            a = a / 10;
            b = b / 10;
        }

        System.out.println("Binary Addition: " + result);
    }
}
