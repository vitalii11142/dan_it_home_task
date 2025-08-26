package Task4;

abstract class Figure {
    public abstract double getArea();
    public abstract double getPerimeter();
}

class Square extends Figure {
    double side;

    public Square(double side) {
        this.side = side;
    }

    public double getArea() {
        return side * side;
    }

    public double getPerimeter() {
        return 4 * side;
    }

    public String toString() {
        return "Square{side=" + side + "}";
    }
}

class Triangle extends Figure {
    double base, height, side1, side2, side3;

    public Triangle(double base, double height, double side1, double side2, double side3) {
        this.base = base;
        this.height = height;
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getArea() {
        return 0.5 * base * height;
    }

    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    public String toString() {
        return "Triangle{base=" + base + ", height=" + height +
                ", side1=" + side1 + ", side2=" + side2 + ", side3=" + side3 + "}";
    }
}

class Circle extends Figure {
    double radius;
    static final double PI = 3.141592653589793;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * PI * radius;
    }

    public String toString() {
        return "Circle{radius=" + radius + "}";
    }
}

public class Program3 {
    public static void main(String[] args) {
        Figure square = new Square(5);
        Figure triangle = new Triangle(6, 4, 3, 4, 5);
        Figure circle = new Circle(3);

        System.out.println("=== Square ===");
        System.out.println(square);
        System.out.println("Area: " + square.getArea());
        System.out.println("Perimeter: " + square.getPerimeter());

        System.out.println("\n=== Triangle ===");
        System.out.println(triangle);
        System.out.println("Area: " + triangle.getArea());
        System.out.println("Perimeter: " + triangle.getPerimeter());

        System.out.println("\n=== Circle ===");
        System.out.println(circle);
        System.out.println("Area: " + circle.getArea());
        System.out.println("Perimeter: " + circle.getPerimeter());
    }
}