
    import java.util.Scanner;

// Base class
class Shape {
    void displayShape() {
        System.out.println("This is a shape.");
    }
}

// Subclass 1: Circle
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    void area() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle = " + area);
    }
}

// Subclass 2: Rectangle
class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    void area() {
        double area = length * width;
        System.out.println("Area of Rectangle = " + area);
    }
}

// Main class
public class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for Circle
        System.out.print("Enter radius of the circle: ");
        double r = sc.nextDouble();
        Circle c = new Circle(r);
        c.displayShape();
        c.area();

        System.out.println();

        // Input for Rectangle
        System.out.print("Enter length of the rectangle: ");
        double l = sc.nextDouble();
        System.out.print("Enter width of the rectangle: ");
        double w = sc.nextDouble();
        Rectangle rect = new Rectangle(l, w);
        rect.displayShape();
        rect.area();

        sc.close();
    }
}



