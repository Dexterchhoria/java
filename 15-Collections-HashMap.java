// 15 - Collections - HashMap

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        // HASHMAP DECLARATION
        System.out.println("--- HashMap Basics ---");
        HashMap<String, Integer> ages = new HashMap<>();
        
        // ADDING ELEMENTS
        System.out.println("\n--- Adding Elements ---");
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);
        ages.put("David", 28);
        
        System.out.println("Ages: " + ages);
        
        // ACCESSING ELEMENTS
        System.out.println("\n--- Accessing Elements ---");
        System.out.println("Alice's age: " + ages.get("Alice"));
        System.out.println("Bob's age: " + ages.get("Bob"));
        
        // SIZE
        System.out.println("\n--- Size ---");
        System.out.println("Size: " + ages.size());
        
        // CHECKING KEYS/VALUES
        System.out.println("\n--- Checking Keys/Values ---");
        System.out.println("Contains key 'Alice': " + ages.containsKey("Alice"));
        System.out.println("Contains value 30: " + ages.containsValue(30));
        
        // UPDATING VALUE
        System.out.println("\n--- Updating Value ---");
        ages.put("Alice", 26);  // Updates existing key
        System.out.println("After update: " + ages);
        
        // REMOVING ELEMENTS
        System.out.println("\n--- Removing Elements ---");
        ages.remove("Bob");
        System.out.println("After remove Bob: " + ages);
        
        // ITERATING
        System.out.println("\n--- Iterating ---");
        System.out.println("Using keySet:");
        for (String name : ages.keySet()) {
            System.out.println(name + ": " + ages.get(name));
        }
        
        System.out.println("\nUsing entrySet:");
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        // GET OR DEFAULT
        System.out.println("\n--- Get or Default ---");
        System.out.println("Frank's age: " + ages.getOrDefault("Frank", 0));
        
        // CLEAR
        HashMap<String, Integer> temp = new HashMap<>(ages);
        temp.clear();
        System.out.println("\nAfter clear, size: " + temp.size());
    }
}
