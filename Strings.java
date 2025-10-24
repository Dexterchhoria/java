// 09 - Strings in Java

public class Strings {
    public static void main(String[] args) {
        // STRING DECLARATION
        System.out.println("--- String Basics ---");
        String str1 = "Hello";
        String str2 = new String("World");
        String str3 = "Hello";  // String pool
        
        System.out.println("str1: " + str1);
        System.out.println("str2: " + str2);
        
        // STRING CONCATENATION
        System.out.println("\n--- Concatenation ---");
        String greeting = str1 + " " + str2;
        System.out.println("Concatenated: " + greeting);
        
        String result = str1.concat(" Java");
        System.out.println("Using concat(): " + result);
        
        // STRING LENGTH
        System.out.println("\n--- String Length ---");
        System.out.println("Length: " + greeting.length());
        
        // ACCESSING CHARACTERS
        System.out.println("\n--- Accessing Characters ---");
        System.out.println("First char: " + greeting.charAt(0));
        System.out.println("Last char: " + greeting.charAt(greeting.length() - 1));
        
        // STRING COMPARISON
        System.out.println("\n--- String Comparison ---");
        String s1 = "apple", s2 = "banana";
        System.out.println("s1.equals(s2): " + s1.equals(s2));
        System.out.println("s1.equalsIgnoreCase(\"APPLE\"): " + s1.equalsIgnoreCase("APPLE"));
        System.out.println("s1.compareTo(s2): " + s1.compareTo(s2));
        System.out.println("s1 == s3: " + (str1 == str3));  // Reference comparison
        
        // SUBSTRING
        System.out.println("\n--- Substring ---");
        String text = "Hello World";
        System.out.println("Substring(0,5): " + text.substring(0, 5));
        System.out.println("Substring(6): " + text.substring(6));
        
        // SEARCH
        System.out.println("\n--- Search ---");
        System.out.println("indexOf('o'): " + text.indexOf('o'));
        System.out.println("lastIndexOf('o'): " + text.lastIndexOf('o'));
        System.out.println("contains(\"World\"): " + text.contains("World"));
        System.out.println("startsWith(\"Hello\"): " + text.startsWith("Hello"));
        System.out.println("endsWith(\"World\"): " + text.endsWith("World"));
        
        // REPLACE
        System.out.println("\n--- Replace ---");
        String msg = "Hello World";
        System.out.println("replace('o', 'a'): " + msg.replace('o', 'a'));
        System.out.println("replace(\"World\", \"Java\"): " + msg.replace("World", "Java"));
        
        // CASE CONVERSION
        System.out.println("\n--- Case Conversion ---");
        System.out.println("toUpperCase(): " + text.toUpperCase());
        System.out.println("toLowerCase(): " + text.toLowerCase());
        
        // TRIM
        System.out.println("\n--- Trim ---");
        String spaces = "  Hello  ";
        System.out.println("Before trim: '" + spaces + "'");
        System.out.println("After trim: '" + spaces.trim() + "'");
        
        // SPLIT
        System.out.println("\n--- Split ---");
        String sentence = "Java is awesome";
        String[] words = sentence.split(" ");
        for (String word : words) {
            System.out.println(word);
        }
        
        // STRING BUILDER (Mutable)
        System.out.println("\n--- StringBuilder ---");
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.insert(5, ",");
        sb.delete(5, 6);
        System.out.println("StringBuilder: " + sb.toString());
    }
}
