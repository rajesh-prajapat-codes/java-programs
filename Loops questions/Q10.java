import java.util.Scanner;

public class Q10 {
  public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
    System.out.println("Enter The number: ");
    int num = input.nextInt();
    int sum = 0;

    for (int i = 1; i <= num; i++) {
      sum += i;
    }
    System.out.println("Sum of all numbers: " + sum);
  }
}
