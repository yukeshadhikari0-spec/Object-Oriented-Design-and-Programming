package que3;

public class Main {

    public static void main(String[] args) {

        
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled");
        }

        try {
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array exception handled");
        }

        System.out.println("Program completed.");
    }
}