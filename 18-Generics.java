// 18 - Generics in Java

// GENERIC CLASS
class Box<T> {
    private T value;
    
    public Box(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    
    public void setValue(T value) {
        this.value = value;
    }
}

// GENERIC CLASS WITH MULTIPLE PARAMETERS
class Pair<K, V> {
    private K key;
    private V value;
    
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    public void display() {
        System.out.println("(" + key + ", " + value + ")");
    }
}

public class Generics {
    // GENERIC METHOD
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    // GENERIC METHOD WITH RETURN TYPE
    public static <T> T getFirst(T[] array) {
        return array[0];
    }
    
    // BOUNDED TYPE PARAMETER
    public static <T extends Number> double sum(T[] array) {
        double total = 0;
        for (T element : array) {
            total += element.doubleValue();
        }
        return total;
    }
    
    public static void main(String[] args) {
        // GENERIC CLASS
        System.out.println("--- Generic Class ---");
        Box<Integer> intBox = new Box<>(123);
        Box<String> strBox = new Box<>("Hello");
        Box<Double> doubleBox = new Box<>(45.67);
        
        System.out.println("Int Box: " + intBox.getValue());
        System.out.println("String Box: " + strBox.getValue());
        System.out.println("Double Box: " + doubleBox.getValue());
        
        // GENERIC CLASS WITH MULTIPLE PARAMETERS
        System.out.println("\n--- Pair Class ---");
        Pair<Integer, String> p1 = new Pair<>(1, "One");
        Pair<String, Double> p2 = new Pair<>("Pi", 3.14);
        
        p1.display();
        p2.display();
        
        // GENERIC METHOD
        System.out.println("\n--- Generic Method ---");
        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"A", "B", "C"};
        
        System.out.print("Integer array: ");
        printArray(intArray);
        
        System.out.print("String array: ");
        printArray(strArray);
        
        // GENERIC METHOD WITH RETURN
        System.out.println("\nFirst element: " + getFirst(intArray));
        
        // BOUNDED TYPE PARAMETER
        System.out.println("\n--- Bounded Type ---");
        Double[] doubleArray = {1.5, 2.5, 3.5};
        System.out.println("Sum: " + sum(doubleArray));
    }
}
