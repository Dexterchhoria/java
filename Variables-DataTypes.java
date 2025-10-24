// 02 - Variables and Data Types

public class VariablesDataTypes {
    public static void main(String[] args) {
        // INTEGER TYPES
        byte smallNum = 100;              // 1 byte, -128 to 127
        short mediumNum = 1000;           // 2 bytes, -32,768 to 32,767
        int age = 25;                     // 4 bytes, -2^31 to 2^31-1
        long largeNum = 1000000000L;      // 8 bytes, -2^63 to 2^63-1
        
        // FLOATING POINT TYPES
        float price = 19.99f;             // 4 bytes, ~7 decimal digits
        double pi = 3.14159265359;        // 8 bytes, ~15 decimal digits
        
        // CHARACTER TYPE
        char grade = 'A';                 // 2 bytes, Unicode character
        char letter = 65;                 // ASCII value (A)
        
        // BOOLEAN TYPE
        boolean isActive = true;          // true or false
        boolean isComplete = false;
        
        // STRING TYPE (Reference type)
        String name = "John Doe";
        String empty = "";
        
        // CONSTANTS (final keyword)
        final int MAX_SIZE = 100;
        final double TAX_RATE = 0.08;
        
        // TYPE INFERENCE (Java 10+)
        var number = 42;                  // int
        var decimal = 3.14;               // double
        var text = "Hello";               // String
        
        // Output
        System.out.println("Age: " + age);
        System.out.println("Price: $" + price);
        System.out.println("Grade: " + grade);
        System.out.println("Name: " + name);
        System.out.println("Is Active: " + isActive);
        
        // Type sizes
        System.out.println("\nPrimitive Type Sizes:");
        System.out.println("byte: " + Byte.BYTES + " bytes");
        System.out.println("int: " + Integer.BYTES + " bytes");
        System.out.println("long: " + Long.BYTES + " bytes");
        System.out.println("double: " + Double.BYTES + " bytes");
    }
}
