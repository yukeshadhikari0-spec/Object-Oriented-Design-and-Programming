
package que15;

public class Main {

    static void method1() throws Exception {
        int result = 10 / 0;
    }

    static void method2() throws Exception {
        method1();
    }

    static void method3() throws Exception {
        method2();
    }

    public static void main(String[] args) {

        try {
            method3();

        } catch (Exception e) {
            System.out.println("Exception handled in main method");
        }
    }
}
