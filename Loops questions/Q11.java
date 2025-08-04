import java.util.Scanner;

public class Q11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter The number: ");
    int num = input.nextInt();

    boolean isprime = true;

    if (num <= 2) {
      isprime = false;
    } else {
      for (int i = 2; i <= num / 2; i++) {
        if (num % i == 0) {
          isprime = false;
          break;
        }
      }
    }
    if (isprime) {
      System.out.println(num + " Number is a prime");
    } else {
      System.out.println(num + " Number is not a prime");
    }

  }

}


