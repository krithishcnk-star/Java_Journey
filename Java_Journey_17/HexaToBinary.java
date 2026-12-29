class HexaToBinary {

    static void convert(String hexa) {

        String binary = "";

        for (int i = 0; i < hexa.length(); i++) {

            char digit = hexa.charAt(i);

            int num = Character.digit(digit, 16);

            String temp = "";

            for (int j = 0; j < 4; j++) {

                temp = (num % 2) + temp;

                num = num / 2;
            }

            binary = binary + temp;
        }

        System.out.println("Binary: " + binary);
    }

    public static void main(String[] args) {

        String hexa = "2A";

        convert(hexa);
    }
}