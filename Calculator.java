import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        double a;
        double b;
        char op;

        // If Jenkins runs (no input available), use default values
        if (args.length == 3) {
            a = Double.parseDouble(args[0]);
            b = Double.parseDouble(args[1]);
            op = args[2].charAt(0);
        } else {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            a = sc.nextDouble();

            System.out.print("Enter second number: ");
            b = sc.nextDouble();

            System.out.print("Enter operation (+ - * /): ");
            op = sc.next().charAt(0);

            sc.close();
        }

        double result = 0;

        if (op == '+') {
            result = a + b;
        } else if (op == '-') {
            result = a - b;
        } else if (op == '*') {
            result = a * b;
        } else if (op == '/') {
            if (b != 0) {
                result = a / b;
            } else {
                System.out.println("Cannot divide by zero");
                return;
            }
        } else {
            System.out.println("Invalid operator");
            return;
        }

        System.out.println("Result = " + result);
    }
}
