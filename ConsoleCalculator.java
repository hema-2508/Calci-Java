package Calculator;

import java.util.Scanner;
import java.util.InputMismatchException;

public class ConsoleCalculator {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("       JAVA CONSOLE CALCULATOR     ");

        boolean continueCalculation = true;

        while (continueCalculation) {
            try {
                displayMenu();
                int choice = getMenuChoice();

                if (choice == 5) {
                    System.out.println("\n End!");
                    continueCalculation = false;
                } else if (choice >= 1 && choice <= 4) {
                    performCalculation(choice);
                } else {
                    System.out.println("Invalid choice! Please select 1-5.");
                }

            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        scanner.close();
    }


    private static void displayMenu() {
        System.out.println("\n CALCULATOR MENU");
        System.out.println("─────────────────────");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        System.out.println("─────────────────────");
        System.out.print("Choose an operation (1-5): ");
    }


    private static int getMenuChoice() {
        try {
            int choice;
            choice = scanner.nextInt();
            return choice;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println(" Invalid input! Please enter a number (1-5).");
            return -1;
        }
    }


    private static void performCalculation(int choice) {
        try {
            System.out.print("\nEnter first number: ");
            double num1 = getValidNumber();

            System.out.print("Enter second number: ");
            double num2 = getValidNumber();

            double result = 0;
            String operation = "";
            String symbol = "";

            switch (choice) {
                case 1:
                    result = addition(num1, num2);
                    operation = "Addition";
                    symbol = "+";
                    break;
                case 2:
                    result = subtraction(num1, num2);
                    operation = "Subtraction";
                    symbol = "-";
                    break;
                case 3:
                    result = multiplication(num1, num2);
                    operation = "Multiplication";
                    symbol = "×";
                    break;
                case 4:
                    result = division(num1, num2);
                    operation = "Division";
                    symbol = "÷";
                    break;
            }

            displayResult(num1, num2, result, operation, symbol);

        } catch (ArithmeticException e) {
            System.out.println("Mathematical Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error during calculation: " + e.getMessage());
        }

        askToContinue();
    }


    private static double getValidNumber() {
        while (true) {
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.print("Invalid number format! Please enter a valid number: ");
                scanner.nextLine();
            }
        }
    }


    public static double addition(double a, double b) {
        return a + b;
    }


    public static double subtraction(double a, double b) {
        return a - b;
    }


    public static double multiplication(double a, double b) {
        return a * b;
    }


    public static double division(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed!");
        }
        return a / b;
    }


    private static void displayResult(double num1, double num2, double result,
                                      String operation, String symbol) {
        System.out.println("\n CALCULATION RESULT");
        System.out.println("═══════════════════════");
        System.out.println("Operation: " + operation);

        String formattedNum1 = formatNumber(num1);
        String formattedNum2 = formatNumber(num2);
        String formattedResult = formatNumber(result);

        System.out.println("Expression: " + formattedNum1 + " " + symbol + " " + formattedNum2);
        System.out.println("Result: " + formattedResult);
        System.out.println("═══════════════════════");

        if (symbol.equals("÷") && num2 != 0) {
            double remainder = num1 % num2;
            if (remainder != 0) {
                System.out.println("Remainder: " + formatNumber(remainder));
            }
        }
    }


    private static String formatNumber(double number) {
        if (number == (long) number) {
            return String.format("%d", (long) number);
        } else {
            return String.format("%.4f", number);
        }
    }


    private static void askToContinue() {
        System.out.print("\nWould you like to perform another calculation? (y/n): ");
        scanner.nextLine(); // Consume newline
        String choice = scanner.nextLine().trim().toLowerCase();

        if (!choice.equals("y") && !choice.equals("yes")) {
            System.out.println("\n End!!");
            scanner.close();
            System.exit(0);
        }
    }


    private static void pauseForInput() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
