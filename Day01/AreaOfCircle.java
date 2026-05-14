// Introduces Math.PI — a built-in constant in Java
// Also shows Math.pow() for exponentiation

public class AreaOfCircle {

    public static void main(String[] args) {

        double radius = 7.0;

        double area = Math.PI * radius * radius;

        
        double areaV2 = Math.PI * Math.pow(radius, 2);

   
        double circumference = 2 * Math.PI * radius;

        System.out.println("Radius:        " + radius);
        System.out.println("Area:          " + area);
        System.out.println("Area (v2):     " + areaV2);  
        System.out.println("Circumference: " + circumference);


    }
}