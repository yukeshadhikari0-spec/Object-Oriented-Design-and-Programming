
package Week_2_Workshop;

// Parent class
class Animal {

    public void sound() {
        System.out.println("Animal makes a sound.");
    }
}

// First child class
class Dog extends Animal {

    // Method Overriding
    @Override
    public void sound() {
        System.out.println("Bark");
    }
}

// Second child class
class Cat extends Animal {

    // Method Overriding
    @Override
    public void sound() {
        System.out.println("Meow");
    }
}

// Main class
public class qn3 {

    public static void main(String[] args) {

        // Creating objects
        Dog dog = new Dog();
        Cat cat = new Cat();

        // Calling sound() methods
        dog.sound();
        cat.sound();
    }
}
