package task_2;

public class Operators {

	// OperatorExamples.java
	public class OperatorExamples {
	    public static void main(String[] args) {

	        // ===================== ARITHMETIC OPERATORS =====================
	        System.out.println("=== ARITHMETIC OPERATORS ===");
	        int a = 20, b = 6, c = 15;

	        System.out.println("First number (a): " + a);
	        System.out.println("Second number (b): " + b);
	        System.out.println("Third number (c): " + c);

	        System.out.println("Addition (a + b): " + (a + b));
	        System.out.println("Subtraction (a - b): " + (a - b));
	        System.out.println("Multiplication (a * b): " + (a * b));
	        System.out.println("Division (a / b): " + (a / b));
	        System.out.println("Modulus (a % b): " + (a % b));

	        // ===================== RELATIONAL OPERATORS =====================
	        System.out.println("\n=== RELATIONAL OPERATORS ===");
	        System.out.println("a == b: " + (a == b));
	        System.out.println("a != b: " + (a != b));
	        System.out.println("a > b: " + (a > b));
	        System.out.println("a < b: " + (a < b));
	        System.out.println("a >= b: " + (a >= b));
	        System.out.println("a <= b: " + (a <= b));

	        // ===================== LOGICAL OPERATORS =====================
	        System.out.println("\n=== LOGICAL OPERATORS ===");
	        boolean condition1 = (a > 10);
	        boolean condition2 = (b < 10);

	        System.out.println("Condition1 (a > 10): " + condition1);
	        System.out.println("Condition2 (b < 10): " + condition2);
	        System.out.println("Logical AND (condition1 && condition2): " + (condition1 && condition2));
	        System.out.println("Logical OR (condition1 || condition2): " + (condition1 || condition2));
	        System.out.println("Logical NOT (!condition1): " + (!condition1));

	        // ===================== TERNARY OPERATORS =====================
	        System.out.println("\n=== TERNARY OPERATORS ===");

	        // 1. Minimum of three numbers
	        int min = (a < b) ? ((a < c) ? a : c) : ((b < c) ? b : c);
	        System.out.println("Minimum of (a, b, c): " + min);

	        // 2. Check even or odd
	        System.out.println("a (" + a + ") is " + ((a % 2 == 0) ? "Even" : "Odd"));

	        // 3. Grade assignment
	        int score = 85;
	        String grade = (score >= 90) ? "A"
	                     : (score >= 80) ? "B"
	                     : (score >= 70) ? "C"
	                     : (score >= 60) ? "D"
	                     : "F";
	        System.out.println("Score: " + score + " → Grade: " + grade);

	        // 4. Check if number is positive or negative
	        System.out.println("b (" + b + ") is " + ((b >= 0) ? "Positive" : "Negative"));

	        // 5. Absolute value
	        int num = -25;
	        int absValue = (num >= 0) ? num : -num;
	        System.out.println("Absolute value of " + num + " is: " + absValue);

	        // 6. Leap year check
	        int year = 2024;
	        String leapYear = ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) 
	                            ? "Leap Year" : "Not a Leap Year";
	        System.out.println(year + " is a " + leapYear);
	    }
	}

}
