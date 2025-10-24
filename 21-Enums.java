// 21 - Enumerations

// BASIC ENUM
enum Color {
    RED, GREEN, BLUE
}

// ENUM WITH CONSTRUCTOR AND METHODS
enum Status {
    PENDING(1, "Waiting"),
    APPROVED(2, "Accepted"),
    REJECTED(3, "Denied");
    
    private int code;
    private String description;
    
    Status(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
}

// ENUM WITH ABSTRACT METHOD
enum Operation {
    ADD {
        public int apply(int a, int b) {
            return a + b;
        }
    },
    SUBTRACT {
        public int apply(int a, int b) {
            return a - b;
        }
    },
    MULTIPLY {
        public int apply(int a, int b) {
            return a * b;
        }
    };
    
    public abstract int apply(int a, int b);
}

public class Enums {
    public static void main(String[] args) {
        // BASIC ENUM
        System.out.println("--- Basic Enum ---");
        Color myColor = Color.RED;
        System.out.println("Color: " + myColor);
        
        if (myColor == Color.RED) {
            System.out.println("Color is RED");
        }
        
        // ENUM VALUES
        System.out.println("\n--- Enum Values ---");
        for (Color color : Color.values()) {
            System.out.println(color);
        }
        
        // ENUM WITH CONSTRUCTOR
        System.out.println("\n--- Enum with Constructor ---");
        Status status = Status.APPROVED;
        System.out.println("Status: " + status);
        System.out.println("Code: " + status.getCode());
        System.out.println("Description: " + status.getDescription());
        
        // SWITCH WITH ENUM
        System.out.println("\n--- Switch with Enum ---");
        Color light = Color.GREEN;
        
        switch (light) {
            case RED:
                System.out.println("Stop!");
                break;
            case GREEN:
                System.out.println("Go!");
                break;
            case BLUE:
                System.out.println("Caution");
                break;
        }
        
        // ENUM WITH ABSTRACT METHOD
        System.out.println("\n--- Enum with Abstract Method ---");
        System.out.println("5 + 3 = " + Operation.ADD.apply(5, 3));
        System.out.println("5 - 3 = " + Operation.SUBTRACT.apply(5, 3));
        System.out.println("5 * 3 = " + Operation.MULTIPLY.apply(5, 3));
    }
}
