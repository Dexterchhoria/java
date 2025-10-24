// 10 - Object-Oriented Programming - Classes and Objects

class Person {
    // INSTANCE VARIABLES (Fields)
    private String name;
    private int age;
    
    // DEFAULT CONSTRUCTOR
    public Person() {
        this.name = "Unknown";
        this.age = 0;
    }
    
    // PARAMETERIZED CONSTRUCTOR
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // GETTER METHODS
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // SETTER METHODS
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }
    
    // INSTANCE METHOD
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// CLASS WITH STATIC MEMBERS
class Counter {
    private static int count = 0;
    
    public Counter() {
        count++;
    }
    
    public static int getCount() {
        return count;
    }
}

public class OOPClasses {
    public static void main(String[] args) {
        // CREATING OBJECTS
        System.out.println("--- Creating Objects ---");
        Person p1 = new Person();
        p1.display();
        
        Person p2 = new Person("Alice", 25);
        p2.display();
        
        // USING SETTERS
        System.out.println("\n--- Using Setters ---");
        p1.setName("Bob");
        p1.setAge(30);
        p1.display();
        
        // USING GETTERS
        System.out.println("\n--- Using Getters ---");
        System.out.println("Name: " + p2.getName());
        System.out.println("Age: " + p2.getAge());
        
        // STATIC MEMBERS
        System.out.println("\n--- Static Members ---");
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        System.out.println("Count: " + Counter.getCount());
    }
}
