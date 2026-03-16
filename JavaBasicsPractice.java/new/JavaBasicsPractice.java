import java.util.Scanner;

public class JavaBasicsPractice {

    public static void main(String[] args) {

        // ============================================================
        // 1. JAVA COMMENTS
        // ============================================================

        // This is a single-line comment

        /*
         * This is a multi-line comment.
         * It can span multiple lines.
         */

        /**
         * This is a Javadoc comment.
         * Used to document classes and methods.
         */

        System.out.println("=== 1. Java Comments ===");
        System.out.println("Comments are non-executable lines in Java.");


        // ============================================================
        // 2. JAVA BASIC DATA TYPES
        // ============================================================

        System.out.println("\n=== 2. Java Basic Data Types ===");

        byte myByte = 100;
        short myShort = 30000;
        int myInt = 100000;
        long myLong = 9999999999L;
        float myFloat = 3.14f;
        double myDouble = 3.141592653589793;
        char myChar = 'A';
        boolean myBoolean = true;

        System.out.println("byte: " + myByte);
        System.out.println("short: " + myShort);
        System.out.println("int: " + myInt);
        System.out.println("long: " + myLong);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("char: " + myChar);
        System.out.println("boolean: " + myBoolean);


        // ============================================================
        // 3. JAVA VARIABLES
        // ============================================================

        System.out.println("\n=== 3. Java Variables ===");

        // Local variable
        int age = 20;

        // Constant variable (final)
        final double PI = 3.14159;

        // String variable
        String name = "Alice";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("PI (constant): " + PI);


        // ============================================================
        // 4. ARITHMETIC OPERATORS
        // ============================================================

        System.out.println("\n=== 4. Arithmetic Operators ===");

        int a = 20, b = 6;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition       (a + b) = " + (a + b));
        System.out.println("Subtraction    (a - b) = " + (a - b));
        System.out.println("Multiplication (a * b) = " + (a * b));
        System.out.println("Division       (a / b) = " + (a / b));
        System.out.println("Modulus        (a % b) = " + (a % b));

        // Increment and Decrement
        int x = 5;
        System.out.println("x = " + x);
        System.out.println("x++ (post-increment): " + x++);
        System.out.println("x after post-increment: " + x);
        System.out.println("++x (pre-increment): " + (++x));


        // ============================================================
        // 5. OPERATOR PRECEDENCE
        // ============================================================

        System.out.println("\n=== 5. Operator Precedence ===");

        int result1 = 10 + 2 * 5;           // * before +
        int result2 = (10 + 2) * 5;         // () overrides
        int result3 = 100 / 5 + 3 * 2 - 1; // / and * before + and -

        System.out.println("10 + 2 * 5        = " + result1 + "  (* before +)");
        System.out.println("(10 + 2) * 5      = " + result2 + "  (parentheses first)");
        System.out.println("100 / 5 + 3 * 2 - 1 = " + result3);

        // Precedence order (high to low):
        // 1. ()  2. ++/--  3. * / %  4. + -  5. Relational  6. Logical


        // ============================================================
        // 6. TYPE CONVERSION
        // ============================================================

        System.out.println("\n=== 6. Type Conversion ===");

        // Implicit (Widening) - automatic
        int myIntVal = 50;
        double myDoubleVal = myIntVal;   // int → double
        System.out.println("Widening  | int " + myIntVal + " → double: " + myDoubleVal);

        // Explicit (Narrowing) - manual cast
        double price = 99.99;
        int truncated = (int) price;     // double → int (decimal lost)
        System.out.println("Narrowing | double " + price + " → int: " + truncated);

        // char ↔ int
        char letter = 'Z';
        int asciiVal = letter;
        System.out.println("char '" + letter + "' → int (ASCII): " + asciiVal);

        // String conversion
        int num = 42;
        String str = String.valueOf(num);
        System.out.println("int " + num + " → String: \"" + str + "\"");

        int parsed = Integer.parseInt("123");
        System.out.println("String \"123\" → int: " + parsed);


        // ============================================================
        // 7. TAKING USER INPUT IN PROGRAMS
        // ============================================================

        System.out.println("\n=== 7. Taking User Input ===");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();

        System.out.print("Enter your age: ");
        int userAge = scanner.nextInt();

        System.out.print("Enter your GPA: ");
        double userGpa = scanner.nextDouble();

        System.out.println("\n--- Input Summary ---");
        System.out.println("Name : " + userName);
        System.out.println("Age  : " + userAge);
        System.out.println("GPA  : " + userGpa);

        scanner.close();
        System.out.println("\nProgram completed successfully!");
    }
}