// 13 - Abstract Classes and Interfaces

// ABSTRACT CLASS
abstract class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    // Abstract method (no implementation)
    public abstract void makeSound();
    
    // Concrete method
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof!");
    }
}

// INTERFACE
interface Drawable {
    void draw();  // public abstract by default
}

interface Resizable {
    void resize(int width, int height);
}

// IMPLEMENTING MULTIPLE INTERFACES
class Circle implements Drawable, Resizable {
    private int radius;
    
    public Circle(int radius) {
        this.radius = radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing circle with radius: " + radius);
    }
    
    @Override
    public void resize(int width, int height) {
        this.radius = width / 2;
        System.out.println("Resized circle to radius: " + radius);
    }
}

// INTERFACE WITH DEFAULT METHOD (Java 8+)
interface Vehicle {
    void start();
    
    default void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started");
    }
}

public class AbstractInterface {
    public static void main(String[] args) {
        // ABSTRACT CLASS
        System.out.println("--- Abstract Class ---");
        Animal dog = new Dog("Buddy");
        dog.makeSound();
        dog.sleep();
        
        // INTERFACE
        System.out.println("\n--- Interface ---");
        Circle circle = new Circle(5);
        circle.draw();
        circle.resize(20, 20);
        
        // DEFAULT METHOD
        System.out.println("\n--- Default Method ---");
        Car car = new Car();
        car.start();
        car.stop();
    }
}
