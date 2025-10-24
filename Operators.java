// 04 - Operators in Java

public class Operators {
    public static void main(String[] args) {
        // ARITHMETIC OPERATORS
        int a = 10, b = 3;
        System.out.println("--- Arithmetic Operators ---");
        System.out.println("a + b = " + (a + b));  // Addition
        System.out.println("a - b = " + (a - b));  // Subtraction
        System.out.println("a * b = " + (a * b));  // Multiplication
        System.out.println("a / b = " + (a / b));  // Division (integer)
        System.out.println("a % b = " + (a % b));  // Modulus (remainder)
        
        // RELATIONAL OPERATORS
        System.out.println("\n--- Relational Operators ---");
        System.out.println("a == b: " + (a == b));  // Equal to
        System.out.println("a != b: " + (a != b));  // Not equal
        System.out.println("a > b: " + (a > b));    // Greater than
        System.out.println("a < b: " + (a < b));    // Less than
        System.out.println("a >= b: " + (a >= b));  // Greater or equal
        System.out.println("a <= b: " + (a <= b));  // Less or equal
        
        // LOGICAL OPERATORS
        boolean x = true, y = false;
        System.out.println("\n--- Logical Operators ---");
        System.out.println("x && y: " + (x && y));  // AND
        System.out.println("x || y: " + (x || y));  // OR
        System.out.println("!x: " + (!x));          // NOT
        
        // INCREMENT/DECREMENT
        int count = 5;
        System.out.println("\n--- Increment/Decrement ---");
        System.out.println("count: " + count);
        System.out.println("count++: " + count++);  // Post-increment
        System.out.println("After: " + count);
        System.out.println("++count: " + ++count);  // Pre-increment
        System.out.println("count--: " + count--);  // Post-decrement
        System.out.println("After: " + count);
        
        // ASSIGNMENT OPERATORS
        int num = 10;
        System.out.println("\n--- Assignment Operators ---");
        num += 5;  // num = num + 5
        System.out.println("num += 5: " + num);
        num -= 3;  // num = num - 3
        System.out.println("num -= 3: " + num);
        num *= 2;  // num = num * 2
        System.out.println("num *= 2: " + num);
        num /= 4;  // num = num / 4
        System.out.println("num /= 4: " + num);
        num %= 3;  // num = num % 3
        System.out.println("num %= 3: " + num);
        
        // BITWISE OPERATORS
        int p = 5, q = 3;  // 5 = 101, 3 = 011 in binary
        System.out.println("\n--- Bitwise Operators ---");
        System.out.println("p & q: " + (p & q));   // AND: 001 = 1
        System.out.println("p | q: " + (p | q));   // OR: 111 = 7
        System.out.println("p ^ q: " + (p ^ q));   // XOR: 110 = 6
        System.out.println("~p: " + (~p));         // NOT
        System.out.println("p << 1: " + (p << 1)); // Left shift: 1010 = 10
        System.out.println("p >> 1: " + (p >> 1)); // Right shift: 10 = 2
        
        // TERNARY OPERATOR
        int max = (a > b) ? a : b;
        System.out.println("\n--- Ternary Operator ---");
        System.out.println("Max of " + a + " and " + b + ": " + max);
    }
}
