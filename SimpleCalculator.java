import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Simple Calculator =====");
        System.out.println("Available operations: +, -, *, /");
        System.out.println();

        // Get first number
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        // Get operator
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        // Get second number
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        // Perform calculation
        double result;
        boolean validOperation = true;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Cannot divide by zero!");
                    scanner.close();
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Error: Invalid operator!");
                scanner.close();
                return;
        }

        System.out.println();
        System.out.println("Result: " + num1 + " " + operator + " " + num2 + " = " + result);
        System.out.println("==============================");
        System.out.println("done");
        scanner.close();
    }
}
