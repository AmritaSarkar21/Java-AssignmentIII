abstract class Shape {
    String color;
    Shape(String c) { color = c; }
    abstract double calculateArea();
    abstract void draw();
}

class Circle extends Shape {
    double radius;
    Circle(String c, double r) { super(c); radius = r; }
    double calculateArea() { return 3.14 * radius * radius; }
    void draw() { System.out.println("Drawing " + color + " Circle"); }
}

class Rectangle extends Shape {
    double length, breadth;
    Rectangle(String c, double l, double b) { super(c); length = l; breadth = b; }
    double calculateArea() { return length * breadth; }
    void draw() { System.out.println("Drawing " + color + " Rectangle"); }
}

public class a3q4 {
    public static void main(String args[]) {
        Circle c = new Circle("Red", 5);
        Rectangle r = new Rectangle("Blue", 4, 6);
        c.draw(); System.out.println("Area: " + c.calculateArea());
        r.draw(); System.out.println("Area: " + r.calculateArea());
    }
}