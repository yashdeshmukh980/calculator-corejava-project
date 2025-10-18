import java.util.Scanner;

class calculator {
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        calculator calc = new calculator();

        System.out.println("Welcome to the Simple Calculator!");
        System.out.println("Available operations: +, -, *, /");
        System.out.println("Type 'exit' to quit.");

        while (true) {
            try {
                System.out.print("Enter first number: ");
                double num1 = Double.parseDouble(scanner.nextLine());

                System.out.print("Enter operation (+, -, *, /): ");
                String operation = scanner.nextLine();

                System.out.print("Enter second number: ");
                double num2 = Double.parseDouble(scanner.nextLine());

                double result = 0;
                switch (operation) {
                    case "+":
                        result = calc.add(num1, num2);
                        break;
                    case "-":
                        result = calc.subtract(num1, num2);
                        break;
                    case "*":
                        result = calc.multiply(num1, num2);
                        break;
                    case "/":
                        result = calc.divide(num1, num2);
                        break;
                    default:
                        System.out.println("Invalid operation. Please try again.");
                        continue;
                }

                System.out.println("Result: " + result);

            } catch (NumberFormatException e) {
                System.out.println("Invalid number input. Please enter valid numbers.");
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Do another calculation? (yes/no): ");
            String continueCalc = scanner.nextLine().toLowerCase();
            if (!continueCalc.equals("yes")) {
                break;
            }
        }

        System.out.println("Thank you for using the calculator!");
        scanner.close();
    }
}
