
package que21;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        FileReader fr = null;

        try {
            fr = new FileReader("test.txt");
            System.out.println("File opened successfully");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());

        } finally {
            try {
                if (fr != null) {
                    fr.close();
                    System.out.println("File closed successfully");
                }
            } catch (IOException e) {
                System.out.println("Error closing file");
            }
        }
    }
}
