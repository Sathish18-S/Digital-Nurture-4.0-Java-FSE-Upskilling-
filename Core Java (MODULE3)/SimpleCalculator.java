import java.util.*;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double first = scanner.nextDouble();
        double second = scanner.nextDouble();
        String op = scanner.next();
        double result;
        if (op.equals("+")) {
            result = first + second;
        } else if (op.equals("-")) {
            result = first - second;
        } else if (op.equals("*")) {
            result = first * second;
        } else if (op.equals("/")) {
            if (second == 0) {
                System.out.println("Cannot divide by zero");
                scanner.close();
                return;
            }
            result = first / second;
        } else {
            System.out.println("Invalid operation");
            scanner.close();
            return;
        }
        System.out.println(result);
        scanner.close();
    }
}
