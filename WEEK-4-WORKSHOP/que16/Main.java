
package que16;

public class Main {

    static void test() {
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Exception caught in test method");
            throw e;
        }
    }

    public static void main(String[] args) {

        try {
            test();

        } catch (ArithmeticException e) {
            System.out.println("Exception rethrown and handled in main");
        }
    }
}
