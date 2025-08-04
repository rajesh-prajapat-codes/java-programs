
import java.util.Scanner;

public class Q4 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter The table num: ");
    int num = input.nextInt();
    for (int i = 10; i >= 1; i--) {
      System.out.println(" " + num * i);
    }
  }
}