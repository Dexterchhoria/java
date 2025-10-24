// 03 - Input and Output Operations

import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // BASIC INPUT
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.println("Hello, " + name + "! You are " + age + " years old.");
        
        // MULTIPLE INPUTS
        System.out.print("\nEnter three numbers: ");
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int z = scanner.nextInt();
        System.out.println("Sum: " + (x + y + z));
        
        // FORMATTED OUTPUT
        double price = 19.99;
        System.out.println("\n--- Formatted Output ---");
        System.out.printf("Price: $%.2f\n", price);
        System.out.printf("Name: %-10s Age: %d\n", "Alice", 25);
        System.out.printf("Hex: %x, Octal: %o\n", 255, 255);
        
        // STRING FORMATTING
        String formatted = String.format("Total: $%.2f", 123.456);
        System.out.println(formatted);
        
        scanner.close();
    }
}
