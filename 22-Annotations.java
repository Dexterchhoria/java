// 22 - Annotations

import java.lang.annotation.*;

// CUSTOM ANNOTATION
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Test {
    String value() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Author {
    String name();
    String date();
}

// USING ANNOTATIONS
@Author(name = "John Doe", date = "2024-01-01")
class Calculator {
    @Test("Addition test")
    public int add(int a, int b) {
        return a + b;
    }
    
    @Deprecated
    public int oldMethod() {
        return 0;
    }
    
    @Override
    public String toString() {
        return "Calculator class";
    }
}

public class Annotations {
    public static void main(String[] args) {
        // BUILT-IN ANNOTATIONS
        System.out.println("--- Built-in Annotations ---");
        Calculator calc = new Calculator();
        System.out.println(calc.toString());
        
        // CUSTOM ANNOTATIONS
        System.out.println("\n--- Custom Annotations ---");
        
        // Get class annotations
        if (calc.getClass().isAnnotationPresent(Author.class)) {
            Author author = calc.getClass().getAnnotation(Author.class);
            System.out.println("Author: " + author.name());
            System.out.println("Date: " + author.date());
        }
        
        // Get method annotations
        try {
            java.lang.reflect.Method method = calc.getClass().getMethod("add", int.class, int.class);
            if (method.isAnnotationPresent(Test.class)) {
                Test test = method.getAnnotation(Test.class);
                System.out.println("Test: " + test.value());
            }
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
