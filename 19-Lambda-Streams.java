// 19 - Lambda Expressions and Streams (Java 8+)

import java.util.*;
import java.util.stream.*;

// FUNCTIONAL INTERFACE
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class LambdaStreams {
    public static void main(String[] args) {
        // LAMBDA EXPRESSIONS
        System.out.println("--- Lambda Expressions ---");
        
        // Lambda with functional interface
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        
        System.out.println("5 + 3 = " + add.calculate(5, 3));
        System.out.println("5 * 3 = " + multiply.calculate(5, 3));
        
        // Lambda with Runnable
        Runnable task = () -> System.out.println("Task running");
        task.run();
        
        // STREAMS
        System.out.println("\n--- Streams ---");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter
        System.out.print("Even numbers: ");
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // Map
        System.out.print("Squared: ");
        numbers.stream()
               .map(n -> n * n)
               .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // Reduce
        int sum = numbers.stream()
                        .reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);
        
        // Count
        long count = numbers.stream()
                           .filter(n -> n > 5)
                           .count();
        System.out.println("Count > 5: " + count);
        
        // Sorted
        System.out.print("Sorted desc: ");
        numbers.stream()
               .sorted((a, b) -> b - a)
               .forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // STREAM OPERATIONS
        System.out.println("\n--- Stream Operations ---");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        
        // Filter and collect
        List<String> filtered = names.stream()
                                    .filter(s -> s.length() > 4)
                                    .collect(Collectors.toList());
        System.out.println("Names > 4 chars: " + filtered);
        
        // Map to uppercase
        List<String> upper = names.stream()
                                  .map(String::toUpperCase)
                                  .collect(Collectors.toList());
        System.out.println("Uppercase: " + upper);
    }
}
