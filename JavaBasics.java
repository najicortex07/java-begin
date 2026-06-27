import java.util.Scanner;

public class JavaBasics {
    public static void main(String[] args) {
        
        // ===== PRINT STATEMENTS =====
        System.out.println("Welcome to Java Basics!");
        System.out.println("=".repeat(40));
        
        // ===== DATA TYPES =====
        System.out.println("\n--- DATA TYPES ---");
        
        // Integer types
        byte byteVar = 127;
        short shortVar = 32000;
        int intVar = 100;
        long longVar = 9000000000L;
        
        // Decimal types
        float floatVar = 3.14f;
        double doubleVar = 3.14159;
        
        // Character and String
        char charVar = 'A';
        String stringVar = "Hello Java";
        
        // Boolean
        boolean boolVar = true;
        
        System.out.println("Byte: " + byteVar);
        System.out.println("Short: " + shortVar);
        System.out.println("Integer: " + intVar);
        System.out.println("Long: " + longVar);
        System.out.println("Float: " + floatVar);
        System.out.println("Double: " + doubleVar);
        System.out.println("Character: " + charVar);
        System.out.println("String: " + stringVar);
        System.out.println("Boolean: " + boolVar);
        
        // ===== OPERATORS =====
        System.out.println("\n--- OPERATORS ---");
        
        // Arithmetic Operators
        System.out.println("\nArithmetic Operators:");
        int a = 20, b = 10;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        System.out.println("Division (a / b): " + (a / b));
        System.out.println("Modulus (a % b): " + (a % b));
        
        // Comparison Operators
        System.out.println("\nComparison Operators:");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        
        // Logical Operators
        System.out.println("\nLogical Operators:");
        boolean x = true, y = false;
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("x && y (AND): " + (x && y));
        System.out.println("x || y (OR): " + (x || y));
        System.out.println("!x (NOT): " + (!x));
        
        // Assignment Operators
        System.out.println("\nAssignment Operators:");
        int c = 50;
        System.out.println("c = " + c);
        c += 10;
        System.out.println("c += 10: " + c);
        c -= 5;
        System.out.println("c -= 5: " + c);
        c *= 2;
        System.out.println("c *= 2: " + c);
        c /= 3;
        System.out.println("c /= 3: " + c);
        
        // Increment and Decrement
        System.out.println("\nIncrement/Decrement Operators:");
        int d = 15;
        System.out.println("d = " + d);
        System.out.println("d++: " + (d++));
        System.out.println("d after d++: " + d);
        System.out.println("++d: " + (++d));
        System.out.println("d--: " + (d--));
        System.out.println("d after d--: " + d);
        
        // ===== USER INPUT =====
        System.out.println("\n--- USER INPUT ---");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.print("Enter your height (in meters): ");
        double height = scanner.nextDouble();
        
        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();
        
        // Display user input
        System.out.println("\n--- YOUR INFORMATION ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " m");
        System.out.println("Student: " + isStudent);
        
        // Simple calculation with user input
        System.out.println("\n--- SIMPLE CALCULATION ---");
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        System.out.println("Sum: " + (num1 + num1));
        System.out.println("Product: " + (num1 * num2));
        System.out.println("Average: " + ((num1 + num2) / 2));
        
        // Close scanner
        scanner.close();
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("Thank you for learning Java Basics!");
    }
}
