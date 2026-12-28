package que4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Arithmetic Exception");
        System.out.println("2. Array Exception");
        System.out.println("3. Null Pointer Exception");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        try {
            if (choice == 1) {
                int result = 10 / 0;
            } 
            else if (choice == 2) {
                int arr[] = {1, 2, 3};
                System.out.println(arr[5]);
            } 
            else if (choice == 3) {
                String str = null;
                System.out.println(str.length());
            } 
            else {
                System.out.println("Invalid choice!");
            }

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled");
        }

        sc.close();
    }
}