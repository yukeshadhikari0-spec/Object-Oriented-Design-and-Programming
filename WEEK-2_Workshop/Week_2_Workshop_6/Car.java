
package Week_2_Workshop_6;

public class Car extends Vehicle {

    @Override
    public void start() {

        // Calling parent class method
        super.start();

        System.out.println("Car is starting.");
    }
}
