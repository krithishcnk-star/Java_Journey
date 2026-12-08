
import java.util.Scanner;

public class Valley {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of steps: ");
        int n = sc.nextInt();

        System.out.print("Enter hike path (U/D): ");
        String s = sc.next();

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == 'U') {
                level++;
            } else {
                level--;
            }

            if (level == 0 && s.charAt(i) == 'U') {
                valleys++;
            }
        }

        System.out.println("Number of valleys: " + valleys);
    }
}


