
class DecimalToBinary {

    static String convert(int decimal) {

        String binary = "";

        while (decimal > 0) {
            int rem = decimal % 2;
            binary = rem + binary;
            decimal = decimal / 2;
        }

        return binary;
    }

    public static void main(String[] args) {

        int decimal = 25;

        String binary = convert(decimal);

        System.out.println("Binary: " + binary);
    }
}
