package que6;

import java.util.Scanner;


class NegativeNumberException extends Exception {

    NegativeNumberException(String message) {
        super(message);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            if (num < 0) {
                throw new NegativeNumberException(
                    "Negative numbers are not allowed!"
                );
            }

            System.out.println("Number: " + num);

        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}