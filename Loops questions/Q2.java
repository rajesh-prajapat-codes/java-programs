 import java.util.Scanner;
 public class Q2 {

   public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     System.out.println("Enter the last number: ");
     int num = input.nextInt();
     for (int i = num; i >= 1; i--) {
       System.out.println(i);
     }
   }
 }