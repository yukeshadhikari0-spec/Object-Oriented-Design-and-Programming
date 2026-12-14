
package Week_2_Workshop_8;

public class qn8 {

    public static void main(String[] args) {

        // Creating WashingMachine object
        WashingMachine wm = new WashingMachine();

        // Calling concrete method
        wm.turnOn();

        // Calling implemented abstract method
        wm.operate();
    }
}
