import java.util.Scanner;
public class Color {
    public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.print("Enter the color :");
              String c = sc.nextLine();

              if(c.equals("Red"))
              {
                  System.out.print("Stop");
              }
              else if(c.equals("Yellow"))
              {
                  System.out.print("Ready");
              }
              else if(c.equals("Green"))
              {
                  System.out.print("Go");
              }
    }
}
