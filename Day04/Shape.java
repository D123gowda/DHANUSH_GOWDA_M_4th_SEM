package Day04;
class Shape {

    // First method
    int CalculateArea(int side) {
        return side * side;
    }

    // ❌ Trying to overload only by return type
    double calculateArea(int side) {
        return side * side;
    }
}
