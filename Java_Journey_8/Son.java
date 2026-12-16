class Dad{
    int money = 2000;
}
class Son extends Dad{
    public static void main(String Args[])
    {
        Son s1 = new Son();
        System.out.println(s1.money);
    }
}