// 16 - Exception Handling

// CUSTOM EXCEPTION
class DivideByZeroException extends Exception {
    public DivideByZeroException(String message) {
        super(message);
    }
}

public class ExceptionHandling {
    // METHOD THAT THROWS EXCEPTION
    public static double divide(double a, double b) throws DivideByZeroException {
        if (b == 0) {
            throw new DivideByZeroException("Cannot divide by zero!");
        }
        return a / b;
    }
    
    public static void checkAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (age < 18) {
            throw new RuntimeException("Age must be 18 or older");
        }
    }
    
    public static void main(String[] args) {
        // BASIC TRY-CATCH
        System.out.println("--- Basic Exception Handling ---");
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // MULTIPLE CATCH BLOCKS
        System.out.println("\n--- Multiple Catch Blocks ---");
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General exception: " + e.getMessage());
        }
        
        // TRY-CATCH-FINALLY
        System.out.println("\n--- Try-Catch-Finally ---");
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("Null pointer: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }
        
        // CUSTOM EXCEPTION
        System.out.println("\n--- Custom Exception ---");
        try {
            double result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (DivideByZeroException e) {
            System.out.println("Custom exception: " + e.getMessage());
        }
        
        // THROWS KEYWORD
        System.out.println("\n--- Throws Keyword ---");
        try {
            checkAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid argument: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Runtime error: " + e.getMessage());
        }
        
        System.out.println("\nProgram continues...");
    }
}
