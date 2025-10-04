package Java;
import java.util.*;

abstract class Shape {
    abstract double area();

    public void hello() {
        System.out.println("Hello in Shape Abstract class directly called from object without overridding bcs it's normal class");
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length, breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

public class ShapeApp {
    public static void main(String args[]) {
        
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(4,5));

        for (Shape s : shapes) {
            System.out.println(s.getClass().getSimpleName() + " area " + s.area());
        }
    }
}