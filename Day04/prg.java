package Day04;

// Abstract class
abstract class Shape {

    // Abstract methods
    abstract double calculateArea();
    abstract void draw();
}

// Concrete class Triangle
class Triangle extends Shape {

    private double base;
    private double height;

    // Constructor
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Implement calculateArea()
    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }

    // Implement draw()
    @Override
    void draw() {
        System.out.println("Drawing a Triangle");
    }
}

// Main class to test
public class prg {
    public static void main(String[] args) {

        Triangle triangle = new Triangle(10, 5);

        triangle.draw();

        System.out.println("Area of Triangle: " + triangle.calculateArea());
    }
}