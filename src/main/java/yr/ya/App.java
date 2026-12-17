package yr.ya;

public class App {

    // Calculate area of a circle
    public double circleArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative.");
        }
        return Math.PI * radius * radius;
    }

    // Calculate area of a square
    public double squareArea(double side) {
        if (side < 0) {
            throw new IllegalArgumentException("Side cannot be negative.");
        }
        return side * side;
    }

    public static void main(String[] args) {
        App obj = new App();

        System.out.println("Area of Circle = " + obj.circleArea(5));
        System.out.println("Area of Square = " + obj.squareArea(4));
    }
}