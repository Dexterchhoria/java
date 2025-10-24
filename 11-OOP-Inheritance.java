// 11 - Object-Oriented Programming - Inheritance

// BASE CLASS
class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
    
    public void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

// DERIVED CLASS - Single Inheritance
class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // Call parent constructor
        this.breed = breed;
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    public void fetch() {
        System.out.println(name + " is fetching the ball.");
    }
}

// DERIVED CLASS
class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
}

// MULTILEVEL INHERITANCE
class Vehicle {
    protected String brand;
    
    public Vehicle(String brand) {
        this.brand = brand;
    }
    
    public void honk() {
        System.out.println(brand + " goes beep beep!");
    }
}

class Car extends Vehicle {
    protected int doors;
    
    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }
    
    public void display() {
        System.out.println("Car: " + brand + ", Doors: " + doors);
    }
}

class SportsCar extends Car {
    private int topSpeed;
    
    public SportsCar(String brand, int doors, int topSpeed) {
        super(brand, doors);
        this.topSpeed = topSpeed;
    }
    
    public void showInfo() {
        System.out.println("Sports Car: " + brand + ", Top Speed: " + topSpeed + " mph");
    }
}

public class OOPInheritance {
    public static void main(String[] args) {
        // SINGLE INHERITANCE
        System.out.println("--- Single Inheritance ---");
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        dog.eat();
        dog.makeSound();
        dog.fetch();
        
        System.out.println();
        Cat cat = new Cat("Whiskers", 2);
        cat.sleep();
        cat.makeSound();
        
        // POLYMORPHISM
        System.out.println("\n--- Polymorphism ---");
        Animal animal1 = new Dog("Max", 4, "Labrador");
        Animal animal2 = new Cat("Fluffy", 3);
        
        animal1.makeSound();
        animal2.makeSound();
        
        // MULTILEVEL INHERITANCE
        System.out.println("\n--- Multilevel Inheritance ---");
        SportsCar ferrari = new SportsCar("Ferrari", 2, 211);
        ferrari.honk();
        ferrari.display();
        ferrari.showInfo();
    }
}
