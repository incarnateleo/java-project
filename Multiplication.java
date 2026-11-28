import java.util.Scanner;

public class UserInputMultiplication {

    // Reusable method to multiply two numbers
    public static double multiply(double a, double b) {
        return a * b;
    }

    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the first number
        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();

        // Prompt the user for the second number
        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();

        // Call the multiply method and display the result
        double result = multiply(num1, num2);
        System.out.println("Product: " + result);

        // Close the scanner to free up resources
        scanner.close();
    }
}
