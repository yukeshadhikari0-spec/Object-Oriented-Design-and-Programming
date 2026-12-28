
package que10;

import java.io.*;

public class Main {

    static void readFile() throws IOException {
        FileReader fr = new FileReader("test.txt");
        fr.close();
        System.out.println("File read successfully");
    }

    public static void main(String[] args) {

        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Exception handled: " + e);
        }
    }
}
