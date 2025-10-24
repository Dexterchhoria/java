// 05 - Control Flow Statements

public class ControlFlow {
    public static void main(String[] args) {
        // IF STATEMENT
        int age = 18;
        System.out.println("--- If Statement ---");
        if (age >= 18) {
            System.out.println("You are an adult.");
        }
        
        // IF-ELSE STATEMENT
        int score = 75;
        System.out.println("\n--- If-Else Statement ---");
        if (score >= 60) {
            System.out.println("You passed!");
        } else {
            System.out.println("You failed.");
        }
        
        // IF-ELSE IF-ELSE LADDER
        System.out.println("\n--- If-Else If-Else ---");
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // NESTED IF
        boolean hasLicense = true;
        System.out.println("\n--- Nested If ---");
        if (age >= 18) {
            if (hasLicense) {
                System.out.println("You can drive.");
            } else {
                System.out.println("You need a license.");
            }
        } else {
            System.out.println("You are too young to drive.");
        }
        
        // SWITCH STATEMENT
        int day = 3;
        System.out.println("\n--- Switch Statement ---");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }
        
        // SWITCH WITH STRING
        String grade = "B";
        System.out.println("\n--- Switch with String ---");
        switch (grade) {
            case "A":
                System.out.println("Excellent!");
                break;
            case "B":
                System.out.println("Good job!");
                break;
            case "C":
                System.out.println("Fair.");
                break;
            default:
                System.out.println("Keep trying!");
        }
    }
}
