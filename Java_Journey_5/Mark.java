import java.util.Scanner;
public class Mark {
    public static void main(String[] args) {
        int score [] = new int[5];
        Scanner sc = new Scanner(System.in);
         
        System.out.println("Enter 5 scores : ");
        score[0]=sc.nextInt();
        score[0]=sc.nextInt();
        score[0]=sc.nextInt();
        score[0]=sc.nextInt();
        score[0]=sc.nextInt();

        System.out.println("Total Score =" + score[0]+score[1]+score[2]+score[3]+score[4]);
    }
    
}
