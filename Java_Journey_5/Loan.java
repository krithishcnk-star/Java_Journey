import java.util.Scanner;
public class Loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your salary :");
        int salary = sc.nextInt();
        System.out.println("Enter your age :");
        int age = sc.nextInt();

        if( salary >= 20000 || age < 25 )
        {
            System.out.println("Eligible for loan");
            System.out.println("Enter amount");
            int loan = sc.nextInt();

            if(loan<50000)
            {
                System.out.print("Loan available");
            }
            else{
                System.out.print("Loan not available");
            }
        }
        else{
            System.out.print("Not eligible for loan");
            }
        }
    }
    

