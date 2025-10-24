// 24 - Design Patterns

// SINGLETON PATTERN
class Singleton {
    private static Singleton instance;
    
    private Singleton() {}
    
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
    
    public void showMessage() {
        System.out.println("Singleton instance");
    }
}

// FACTORY PATTERN
interface Shape {
    void draw();
}

class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing Square");
    }
}

class ShapeFactory {
    public static Shape createShape(String type) {
        if (type.equals("Circle")) {
            return new Circle();
        } else if (type.equals("Square")) {
            return new Square();
        }
        return null;
    }
}

// BUILDER PATTERN
class User {
    private String name;
    private int age;
    private String email;
    
    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
    }
    
    public static class Builder {
        private String name;
        private int age;
        private String email;
        
        public Builder setName(String name) {
            this.name = name;
            return this;
        }
        
        public Builder setAge(int age) {
            this.age = age;
            return this;
        }
        
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }
        
        public User build() {
            return new User(this);
        }
    }
    
    public void display() {
        System.out.println("User: " + name + ", " + age + ", " + email);
    }
}

public class DesignPatterns {
    public static void main(String[] args) {
        // SINGLETON
        System.out.println("--- Singleton Pattern ---");
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        
        s1.showMessage();
        System.out.println("Same instance: " + (s1 == s2));
        
        // FACTORY
        System.out.println("\n--- Factory Pattern ---");
        Shape shape1 = ShapeFactory.createShape("Circle");
        Shape shape2 = ShapeFactory.createShape("Square");
        
        shape1.draw();
        shape2.draw();
        
        // BUILDER
        System.out.println("\n--- Builder Pattern ---");
        User user = new User.Builder()
                        .setName("Alice")
                        .setAge(25)
                        .setEmail("alice@example.com")
                        .build();
        
        user.display();
    }
}
