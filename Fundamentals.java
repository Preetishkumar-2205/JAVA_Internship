import java.util.Scanner;
public class Fundamentals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input, variables, output
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name);
        System.out.print("Enter two whole numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Operators
        System.out.println("Sum: " + (a + b));
        System.out.println("Difference: " + (a - b));
        System.out.println("Product: " + (a * b));
        if (b != 0) {
            System.out.println("Quotient: " + (a / b) + ", Remainder: " + (a % b));
        } else {
            System.out.println("Cannot divide by zero");
        }

        // Conditional logic
        System.out.println(a + " is " + (a % 2 == 0 ? "even" : "odd"));

        // Loop
        System.out.println("Multiplication table of " + a);
        for (int i = 1; i <= 10; i++) {
            System.out.println(a + " x " + i + " = " + (a * i));
        }

        // Array: largest and average
        int[] marks = {78, 92, 65, 88, 81};
        int max = marks[0];
        int total = 0;
        for (int m : marks) {
            if (m > max) max = m;
            total += m;
        }
        System.out.println("Highest mark: " + max);
        System.out.println("Average: " + (double) total / marks.length);

        // String manipulation: reverse and palindrome check
        System.out.print("Enter a word to check palindrome or not: ");
        String word = sc.next();
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        System.out.println("Reversed: " + reversed);
        System.out.println(word.equalsIgnoreCase(reversed) ? "Palindrome" : "Not a palindrome");

        sc.close();
    }
}
