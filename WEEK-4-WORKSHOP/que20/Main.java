
package que20;

public class Main {

    static void calculate() throws Exception {
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            throw new Exception("Calculation failed", e);
        }
    }

    public static void main(String[] args) {

        try {
            calculate();

        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
