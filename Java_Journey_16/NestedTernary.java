class NestedTernary {
    public static void main(String[] args) {

        int mark = 85;

        String result = (mark >= 90) ? "A Grade" :
                        (mark >= 75) ? "B Grade" :
                        (mark >= 50) ? "C Grade" :
                        "Fail";

        System.out.println(result);
    }
}