
package que14;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Arithmetic Exception");
        System.out.println("2. Array Exception");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        try {
            if (choice == 1) {
                int result = 10 / 0;
            } else if (choice == 2) {
                int arr[] = {1, 2, 3};
                System.out.println(arr[5]);
            }

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception handled: " + e);
        }

        sc.close();
    }
}
