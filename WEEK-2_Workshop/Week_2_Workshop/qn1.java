
package Week_2_Workshop;

// Parent class
class Vehicle {

    public void start() {
        System.out.println("Your vehicle has been started.");
    }
}

// Child class
class Car extends Vehicle {

    // Method Overriding
    @Override
    public void start() {
        System.out.println("Car started.");
    }
}

// Main class
public class qn1 {

    public static void main(String[] args) {

        // Creating an object of Car class
        Car myCar = new Car();

        // Calling the start() method
        myCar.start();
    }
}
