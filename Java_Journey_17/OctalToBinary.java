class OctalToBinary {

    static void convert(int octal) {

        String binary = "";

        while (octal > 0) {

            int digit = octal % 10;

            String temp = "";

            for (int i = 0; i < 3; i++) {
                temp = (digit % 2) + temp;
                digit = digit / 2;
            }

            binary = temp + binary;

            octal = octal / 10;
        }

        System.out.println("Binary: " + binary);
    }

    public static void main(String[] args) {

        int octal = 25;

        convert(octal);
    }
}