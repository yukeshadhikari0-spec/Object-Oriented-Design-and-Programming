package que5;

import java.io.*;

public class Main {

    public static void main(String[] args) {

      
        try {
            FileReader fr = new FileReader("test.txt");
            fr.close();

            System.out.println("File opened successfully");

        } catch (IOException e) {
            System.out.println("Checked Exception: " + e);
        }

      
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }
    }
}