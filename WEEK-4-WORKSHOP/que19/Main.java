
package que19;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int num = sc.nextInt();

            System.out.println("You entered: " + num);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter an integer.");

        } finally {
            sc.close();
        }
    }
}
