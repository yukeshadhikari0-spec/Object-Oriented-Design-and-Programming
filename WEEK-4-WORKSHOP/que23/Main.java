
package que23;

import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            if (age < 18) {
                throw new InvalidAgeException("Invalid age!");
            }

            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("Invalid marks!");
            }

            System.out.println("Age and marks are valid.");

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());

        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
