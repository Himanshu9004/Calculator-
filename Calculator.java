package calculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2;
        char operator;

        System.out.println("Simple Calculator");
        System.out.println("----------------");

        // Get the first number
        System.out.print("Enter first number: ");
        num1 = scanner.nextDouble();

        // Get the operator
        System.out.print("Enter an operator (+, -, *, /): ");
        operator = scanner.next().charAt(0);

        // Get the second number
        System.out.print("Enter second number: ");
        num2 = scanner.nextDouble();

        // Calculate and show result
        double result = 0;
        boolean validOperator = true;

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
                    System.out.println("Error: Cannot divide by zero!");
                    validOperator = false;
                }
                break;
            default:
                System.out.println("Error: Invalid operator!");
                validOperator = false;
        }

        if (validOperator) {
            System.out.println(num1 + " " + operator + " " + num2 + " = " + result);
        }

        scanner.close();
    }
}
