import java.util.Scanner;

public class Q8 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter The number: ");
    int num = input.nextInt();
    
    int fact = 1;
    for (int i = 1; i <= num; i++) {
      fact = fact * i;

    }
    System.out.println(fact);
  }
}
