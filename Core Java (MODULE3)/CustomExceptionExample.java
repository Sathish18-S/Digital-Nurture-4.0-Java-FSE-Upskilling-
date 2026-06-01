import java.util.*;

public class CustomExceptionExample {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String msg) { super(msg); }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        try {
            if (age < 18) throw new InvalidAgeException("Invalid age");
            System.out.println("Valid");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        scanner.close();
    }
}
