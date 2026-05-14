package Day04;
class Shape {

    // Method for Square
    void calculateArea(int side) {
        int area = side * side;
        System.out.println("Area of Square = " + area);
    }

    // Overloaded method for Rectangle
    void calculateArea(int length, int width) {
        int area = length * width;
        System.out.println("Area of Rectangle = " + area);
    }
}

public class ShapeInputHandler {
    public static void main(String[] args) {

        Shape shape = new Shape();

        // Square area
        shape.calculateArea(5);

        // Rectangle area
        shape.calculateArea(6, 4);
    }
}