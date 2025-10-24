// 01 - Hello World and Basic Structure
// This is your first Java program

public class HelloWorld {
    // Main method - entry point of every Java program
    public static void main(String[] args) {
        // Output to console
        System.out.println("Hello, World!");
        
        // Multiple outputs
        System.out.println("Welcome to Java Programming!");
        System.out.println("This is line 1");
        System.out.println("This is line 2");
        
        // Using print instead of println (no newline)
        System.out.print("Same ");
        System.out.print("line\n");
        
        // Formatted output
        System.out.printf("Formatted: %s %d\n", "Number", 42);
    }
}

/*
Key Concepts:
- public class: Class declaration (must match filename)
- static: Method belongs to class, not instance
- void: Method returns nothing
- main(): Entry point of program
- String[] args: Command line arguments
- System.out.println(): Print with newline
- System.out.print(): Print without newline
*/
