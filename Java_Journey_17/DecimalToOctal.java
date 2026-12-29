class DecimalToOctal {

    static String convert(int decimal) {

        String octal = "";

        while (decimal > 0) {
            int rem = decimal % 8;
            octal = rem + octal;
            decimal = decimal / 8;
        }

        return octal;
    }

    public static void main(String[] args) {

        int decimal = 25;

        String octal = convert(decimal);

        System.out.println("Octal: " + octal);
    }
}