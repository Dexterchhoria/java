// 23 - Reflection API

import java.lang.reflect.*;

class Person {
    private String name;
    private int age;
    
    public Person() {
        this.name = "Unknown";
        this.age = 0;
    }
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    
    private void secretMethod() {
        System.out.println("This is a private method");
    }
}

public class Reflection {
    public static void main(String[] args) {
        try {
            // GET CLASS OBJECT
            System.out.println("--- Class Information ---");
            Class<?> cls = Person.class;
            System.out.println("Class name: " + cls.getName());
            System.out.println("Simple name: " + cls.getSimpleName());
            
            // GET CONSTRUCTORS
            System.out.println("\n--- Constructors ---");
            Constructor<?>[] constructors = cls.getConstructors();
            for (Constructor<?> constructor : constructors) {
                System.out.println(constructor);
            }
            
            // GET FIELDS
            System.out.println("\n--- Fields ---");
            Field[] fields = cls.getDeclaredFields();
            for (Field field : fields) {
                System.out.println(field.getName() + " - " + field.getType());
            }
            
            // GET METHODS
            System.out.println("\n--- Methods ---");
            Method[] methods = cls.getDeclaredMethods();
            for (Method method : methods) {
                System.out.println(method.getName());
            }
            
            // CREATE INSTANCE
            System.out.println("\n--- Create Instance ---");
            Constructor<?> constructor = cls.getConstructor(String.class, int.class);
            Object obj = constructor.newInstance("Alice", 25);
            
            // INVOKE METHOD
            Method displayMethod = cls.getMethod("display");
            displayMethod.invoke(obj);
            
            // ACCESS PRIVATE FIELD
            System.out.println("\n--- Access Private Field ---");
            Field nameField = cls.getDeclaredField("name");
            nameField.setAccessible(true);
            System.out.println("Name: " + nameField.get(obj));
            
            // INVOKE PRIVATE METHOD
            System.out.println("\n--- Invoke Private Method ---");
            Method secretMethod = cls.getDeclaredMethod("secretMethod");
            secretMethod.setAccessible(true);
            secretMethod.invoke(obj);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
