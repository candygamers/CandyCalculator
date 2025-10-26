import java.util.Scanner;

public class CandyCalculator {

    private static final int LEFT_HAND_NUMBER = 0;
    private static final int RIGHT_HAND_NUMBER = 1;
    private static final int OPERATOR = 2;

    public static void main(String[] args) {
        CandyCalculator candyCalculator = new CandyCalculator();

        try {
            candyCalculator.loop();

        } catch (Throwable t) {
            System.out.println("Oops, an error occurred: " + t.getMessage());

            t.printStackTrace();
        }
    }

    private void loop() {

        Scanner scanner = new Scanner(System.in);
        String message = "";
        int mode = LEFT_HAND_NUMBER; // 0 = left-hand number, 1 = right-hand number, 2 = operator (+ - / * %)

        double[] numbers = new double[2];

        while (!message.equals("exit")) {

            if (mode > OPERATOR)
                mode = LEFT_HAND_NUMBER;

            if (mode == LEFT_HAND_NUMBER)
                System.out.println("Please type the first number");

            else if (mode == RIGHT_HAND_NUMBER)
                System.out.println("Please type the second number");

            else
                System.out.println("Please type the operator: + - / * %");

            message = scanner.nextLine();

            if (!message.equals("exit"))

                if (mode == LEFT_HAND_NUMBER || mode == RIGHT_HAND_NUMBER) {
                    double result = safeParseDouble(message, mode);
                    if (!Double.isNaN(result)) {
                        numbers[mode] = result;
                        mode++;
                    }
                }
                else {

                    if ("+".equals(message))
                        printOperation(numbers[0], numbers[1], "+", numbers[0] + numbers[1]);

                    else if ("-".equals(message))
                        printOperation(numbers[0], numbers[1], "-", numbers[0] - numbers[1]);

                    else if ("/".equals(message))
                        printOperation(numbers[0], numbers[1], "/", numbers[0] / numbers[1]);

                    else if ("*".equals(message))
                        printOperation(numbers[0], numbers[1], "*", numbers[0] * numbers[1]);

                    else if ("%".equals(message))
                        printOperation(numbers[0], numbers[1], "%", numbers[0] % numbers[1]);

                    else {
                        System.out.println("Invalid operator " + message);

                        continue;
                    }
                    mode++;
                }
        }

        System.out.println("The program has quit. Good luck!");
    }

    private double safeParseDouble(String input, int mode) {
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            if (mode == LEFT_HAND_NUMBER) {
                System.out.println("Invalid input for the first number: " + input);
            } else if (mode == RIGHT_HAND_NUMBER) {
                System.out.println("Invalid input for the second number: " + input);
            }
            return Double.NaN;
        }
    }

    private void printOperation(double lhs, double rhs, String op, double result) {
        if ((op.equals("/") || op.equals("%")) && rhs == 0) {
            System.out.println("Error: Division/Modulo by zero is not allowed.");
            return;
        }
        System.out.println(lhs + " " + op + " " + rhs + " = " + result);
    }
}