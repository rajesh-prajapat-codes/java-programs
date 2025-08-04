
import java.util.Scanner;

// public class Q7 {

//   public static void main(String[] args) {
//     Scanner input = new Scanner(System.in);
//     System.out.println("Enter the num: ");
//     int num = input.nextInt();
//     int sum = 0;
//     for (int i = 1; i <= num; i++) {
//       if (i % 2 == 0) {
//         sum += i;
//       }
//     }
//     System.out.println("Sum Of even Numbers: " + sum);
//   }
// }

public class Q7 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter The last number: ");
    int num = input.nextInt();
    int sum = 0;
    for (int i = 1; i <= num; i++) {
      if (i % 2 == 1) {
        sum = sum + i;

      }
    }
    System.out.println("Sum of odd numbers: " + sum);
  }
}