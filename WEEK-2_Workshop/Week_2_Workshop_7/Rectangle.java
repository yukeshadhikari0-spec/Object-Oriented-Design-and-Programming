
package Week_2_Workshop_7;

// Rectangle inherits Shape
public class Rectangle extends Shape {

    double length;
    double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implementing abstract method
    @Override
    public double area() {
        return length * width;
    }
}
