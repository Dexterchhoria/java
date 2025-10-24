// 12 - Object-Oriented Programming - Polymorphism

// METHOD OVERLOADING (Compile-time Polymorphism)
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

// METHOD OVERRIDING (Runtime Polymorphism)
class Shape {
    public double area() {
        return 0;
    }
    
    public void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

class Rectangle extends Shape {
    private double width, height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double area() {
        return width * height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle");
    }
}

public class OOPPolymorphism {
    public static void main(String[] args) {
        // METHOD OVERLOADING
        System.out.println("--- Method Overloading ---");
        Calculator calc = new Calculator();
        System.out.println("add(5, 3) = " + calc.add(5, 3));
        System.out.println("add(2.5, 3.7) = " + calc.add(2.5, 3.7));
        System.out.println("add(1, 2, 3) = " + calc.add(1, 2, 3));
        
        // METHOD OVERRIDING
        System.out.println("\n--- Method Overriding ---");
        Shape shape1 = new Circle(5);
        Shape shape2 = new Rectangle(4, 6);
        
        shape1.draw();
        System.out.println("Area: " + shape1.area());
        
        shape2.draw();
        System.out.println("Area: " + shape2.area());
        
        // POLYMORPHIC ARRAY
        System.out.println("\n--- Polymorphic Array ---");
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(5, 4),
            new Circle(7)
        };
        
        for (Shape shape : shapes) {
            shape.draw();
            System.out.println("Area: " + shape.area());
        }
    }
}
