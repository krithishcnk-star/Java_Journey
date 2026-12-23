import java.util.Scanner;
public class Find {
    void evenorodd(int num)
    {
        if(num%2==0)
        {
            System.out.println("Even number");
        }
        else{
            System.out.println("Odd number");
        }
    }
public static void main(String args[])
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    int number = sc.nextInt();
    Find obj1 = new Find();
    obj1.evenorodd(number);
}
}
