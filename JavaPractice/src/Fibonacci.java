
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of terms: ");
        int number = sc.nextInt();

        int first = 0, second = 1, next;
        System.out.println("Fibonacci series is: ");

        for (int i = 1; i <= number; i++) {
            System.out.print(first + " ");   // print current term
            next = first + second;           // calculate next term
            first = second;                  // shift first
            second = next;                   // shift second
        }

        
        sc.close();
    }
}