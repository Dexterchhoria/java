// 25 - Optional Class (Java 8+)

import java.util.Optional;

public class OptionalDemo {
    public static Optional<String> findName(String[] names, String search) {
        for (String name : names) {
            if (name.equals(search)) {
                return Optional.of(name);
            }
        }
        return Optional.empty();
    }
    
    public static void main(String[] args) {
        // CREATING OPTIONAL
        System.out.println("--- Creating Optional ---");
        Optional<String> opt1 = Optional.of("Hello");
        Optional<String> opt2 = Optional.empty();
        Optional<String> opt3 = Optional.ofNullable(null);
        
        // IS PRESENT
        System.out.println("\n--- Is Present ---");
        System.out.println("opt1 present: " + opt1.isPresent());
        System.out.println("opt2 present: " + opt2.isPresent());
        
        // GET VALUE
        System.out.println("\n--- Get Value ---");
        if (opt1.isPresent()) {
            System.out.println("Value: " + opt1.get());
        }
        
        // OR ELSE
        System.out.println("\n--- Or Else ---");
        String value1 = opt1.orElse("Default");
        String value2 = opt2.orElse("Default");
        System.out.println("opt1: " + value1);
        System.out.println("opt2: " + value2);
        
        // OR ELSE GET
        String value3 = opt2.orElseGet(() -> "Generated Default");
        System.out.println("opt2 with supplier: " + value3);
        
        // IF PRESENT
        System.out.println("\n--- If Present ---");
        opt1.ifPresent(val -> System.out.println("Value exists: " + val));
        opt2.ifPresent(val -> System.out.println("This won't print"));
        
        // MAP
        System.out.println("\n--- Map ---");
        Optional<Integer> length = opt1.map(String::length);
        System.out.println("Length: " + length.get());
        
        // FILTER
        System.out.println("\n--- Filter ---");
        Optional<String> filtered = opt1.filter(s -> s.length() > 3);
        System.out.println("Filtered present: " + filtered.isPresent());
        
        // PRACTICAL EXAMPLE
        System.out.println("\n--- Practical Example ---");
        String[] names = {"Alice", "Bob", "Charlie"};
        
        Optional<String> found = findName(names, "Bob");
        found.ifPresent(name -> System.out.println("Found: " + name));
        
        Optional<String> notFound = findName(names, "David");
        System.out.println("David found: " + notFound.isPresent());
    }
}
