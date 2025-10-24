// 14 - Collections - ArrayList

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        // ARRAYLIST DECLARATION
        System.out.println("--- ArrayList Basics ---");
        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        
        // ADDING ELEMENTS
        System.out.println("\n--- Adding Elements ---");
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        
        System.out.println("Numbers: " + numbers);
        
        // ADD AT INDEX
        numbers.add(2, 25);
        System.out.println("After add at index 2: " + numbers);
        
        // ACCESSING ELEMENTS
        System.out.println("\n--- Accessing Elements ---");
        System.out.println("First element: " + numbers.get(0));
        System.out.println("Element at index 3: " + numbers.get(3));
        
        // SIZE
        System.out.println("\n--- Size ---");
        System.out.println("Size: " + numbers.size());
        
        // MODIFYING ELEMENTS
        System.out.println("\n--- Modifying Elements ---");
        numbers.set(0, 100);
        System.out.println("After set(0, 100): " + numbers);
        
        // REMOVING ELEMENTS
        System.out.println("\n--- Removing Elements ---");
        numbers.remove(2);  // Remove by index
        System.out.println("After remove(2): " + numbers);
        
        numbers.remove(Integer.valueOf(40));  // Remove by value
        System.out.println("After remove(40): " + numbers);
        
        // CHECKING ELEMENTS
        System.out.println("\n--- Checking Elements ---");
        System.out.println("Contains 20: " + numbers.contains(20));
        System.out.println("Index of 30: " + numbers.indexOf(30));
        System.out.println("Is empty: " + numbers.isEmpty());
        
        // ITERATING
        System.out.println("\n--- Iterating ---");
        System.out.print("For loop: ");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i) + " ");
        }
        System.out.println();
        
        System.out.print("Enhanced for: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // SORTING
        System.out.println("\n--- Sorting ---");
        ArrayList<Integer> unsorted = new ArrayList<>();
        unsorted.add(5);
        unsorted.add(2);
        unsorted.add(8);
        unsorted.add(1);
        
        System.out.println("Before sort: " + unsorted);
        Collections.sort(unsorted);
        System.out.println("After sort: " + unsorted);
        
        // REVERSE
        Collections.reverse(unsorted);
        System.out.println("Reversed: " + unsorted);
        
        // CLEAR
        ArrayList<Integer> temp = new ArrayList<>(numbers);
        temp.clear();
        System.out.println("\nAfter clear, size: " + temp.size());
    }
}
