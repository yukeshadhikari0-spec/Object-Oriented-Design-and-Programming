
package Week_2_Workshop_7;

// Circle inherits Shape
public class Circle extends Shape {

    double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implementing abstract method
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
