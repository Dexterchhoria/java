// 08 - Arrays in Java

import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {
        // ARRAY DECLARATION AND INITIALIZATION
        System.out.println("--- Array Basics ---");
        int[] numbers = new int[5];  // Declaration
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;
        
        // Initialize during declaration
        int[] scores = {85, 90, 78, 92, 88};
        int[] values = new int[]{1, 2, 3, 4, 5};
        
        // ACCESSING ELEMENTS
        System.out.println("First element: " + numbers[0]);
        System.out.println("Last element: " + numbers[numbers.length - 1]);
        
        // ARRAY LENGTH
        System.out.println("Array length: " + scores.length);
        
        // ITERATING THROUGH ARRAY
        System.out.println("\n--- Iterating Array ---");
        System.out.print("Scores: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();
        
        // ENHANCED FOR LOOP
        System.out.print("Values: ");
        for (int val : values) {
            System.out.print(val + " ");
        }
        System.out.println();
        
        // MULTIDIMENSIONAL ARRAYS
        System.out.println("\n--- 2D Arrays ---");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        // ARRAY OPERATIONS
        System.out.println("\n--- Array Operations ---");
        int[] arr = {5, 2, 8, 1, 9};
        
        // Find sum
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        System.out.println("Sum: " + sum);
        
        // Find max
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Max: " + max);
        
        // ARRAYS CLASS METHODS
        System.out.println("\n--- Arrays Class Methods ---");
        int[] unsorted = {5, 2, 8, 1, 9};
        
        System.out.println("Before sort: " + Arrays.toString(unsorted));
        Arrays.sort(unsorted);
        System.out.println("After sort: " + Arrays.toString(unsorted));
        
        // Binary search (array must be sorted)
        int index = Arrays.binarySearch(unsorted, 8);
        System.out.println("Index of 8: " + index);
        
        // Fill array
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("Filled array: " + Arrays.toString(filled));
        
        // Copy array
        int[] copy = Arrays.copyOf(scores, scores.length);
        System.out.println("Copied array: " + Arrays.toString(copy));
    }
}
