
package que17;

class MyCheckedException extends Exception {
    MyCheckedException(String message) {
        super(message);
    }
}

public class Main {

    static void checkNumber(int num) throws MyCheckedException {
        if (num < 0) {
            throw new MyCheckedException("Negative number not allowed");
        }
        System.out.println("Valid number: " + num);
    }

    public static void main(String[] args) {

        try {
            checkNumber(-5);

        } catch (MyCheckedException e) {
            System.out.println(e.getMessage());
        }

        // Unchecked exception example
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception handled");
        }
    }
}
