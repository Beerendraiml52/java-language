import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take first number
        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        // Take operator (+, -, *, /)
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        // Take second number
        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        double result;

        // Perform calculation based on operator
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
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                    return;
                }
                break;

            default:
                System.out.println("Invalid operator!");
                return;
        }

        System.out.println("Result: " + result);
        input.close();
    }
}
