
package que25;

public class Main {

    // throws declares an exception
    static void checkAge(int age) throws Exception {

        if (age < 18) {
            // throw manually generates an exception
            throw new Exception("Age must be 18 or above!");
        }

        System.out.println("You are eligible.");
    }

    public static void main(String[] args) {

        try {
            checkAge(16);

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
