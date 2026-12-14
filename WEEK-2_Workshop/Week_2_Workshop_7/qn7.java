
package Week_2_Workshop_7;

public class qn7 {

    public static void main(String[] args) {

        // Creating Circle object with radius 5
        Circle circle = new Circle(5);

        // Creating Rectangle object with length 10 and width 5
        Rectangle rectangle = new Rectangle(10, 5);

        // Printing areas
        System.out.println("Area of Circle: " + circle.area());

        System.out.println("Area of Rectangle: " + rectangle.area());
    }
}
