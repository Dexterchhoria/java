// 06 - Loops in Java

public class Loops {
    public static void main(String[] args) {
        // FOR LOOP
        System.out.println("--- For Loop ---");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // FOR LOOP - Counting down
        System.out.println("\nCountdown: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // FOR LOOP - Step by 2
        System.out.println("\nEven numbers: ");
        for (int i = 0; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // WHILE LOOP
        System.out.println("\n--- While Loop ---");
        int count = 1;
        while (count <= 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
        
        // DO-WHILE LOOP
        System.out.println("\n--- Do-While Loop ---");
        int num = 1;
        do {
            System.out.print(num + " ");
            num++;
        } while (num <= 5);
        System.out.println();
        
        // DO-WHILE - Executes at least once
        System.out.println("\nDo-While (condition false): ");
        int x = 10;
        do {
            System.out.print(x + " ");
            x++;
        } while (x < 10);  // Condition is false, but executes once
        System.out.println();
        
        // NESTED LOOPS
        System.out.println("\n--- Nested Loops ---");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }
        
        // BREAK STATEMENT
        System.out.println("\n--- Break Statement ---");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                break;  // Exit loop when i is 6
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // CONTINUE STATEMENT
        System.out.println("\n--- Continue Statement ---");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;  // Skip even numbers
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // ENHANCED FOR LOOP (for-each)
        System.out.println("\n--- Enhanced For Loop ---");
        int[] arr = {10, 20, 30, 40, 50};
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
