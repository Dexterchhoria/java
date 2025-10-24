// 07 - Methods in Java

public class Methods {
    // METHOD DECLARATION
    public static void greet() {
        System.out.println("Hello from method!");
    }
    
    // METHOD WITH PARAMETERS
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static double multiply(double x, double y) {
        return x * y;
    }
    
    // METHOD WITH ARRAY PARAMETER
    public static void printArray(int[] arr) {
        System.out.print("Array elements: ");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
    
    // METHOD OVERLOADING
    public static int sum(int a, int b) {
        return a + b;
    }
    
    public static double sum(double a, double b) {
        return a + b;
    }
    
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
    
    // VARARGS (Variable Arguments)
    public static int sumAll(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
    
    // RECURSIVE METHOD
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    public static void main(String[] args) {
        // CALLING METHODS
        System.out.println("--- Basic Methods ---");
        greet();
        
        int result = add(5, 3);
        System.out.println("5 + 3 = " + result);
        
        double product = multiply(2.5, 4.0);
        System.out.println("2.5 * 4.0 = " + product);
        
        // ARRAY METHOD
        System.out.println("\n--- Array Method ---");
        int[] numbers = {1, 2, 3, 4, 5};
        printArray(numbers);
        
        // METHOD OVERLOADING
        System.out.println("\n--- Method Overloading ---");
        System.out.println("sum(5, 3) = " + sum(5, 3));
        System.out.println("sum(2.5, 3.7) = " + sum(2.5, 3.7));
        System.out.println("sum(1, 2, 3) = " + sum(1, 2, 3));
        
        // VARARGS
        System.out.println("\n--- Varargs ---");
        System.out.println("sumAll(1, 2, 3) = " + sumAll(1, 2, 3));
        System.out.println("sumAll(1, 2, 3, 4, 5) = " + sumAll(1, 2, 3, 4, 5));
        
        // RECURSION
        System.out.println("\n--- Recursion ---");
        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Fibonacci(7): " + fibonacci(7));
    }
}
