class DecimalToHexa {

    static void convert(int num) {

        char[] hex = "0123456789ABCDEF".toCharArray();

        String result = "";

        while (num > 0) {

            int remainder = num % 16;

            result = hex[remainder] + result;

            num = num / 16;
        }

        System.out.println("Hexadecimal: " + result);
    }

    public static void main(String[] args) {

        int num = 26;

        convert(num);
    }
}