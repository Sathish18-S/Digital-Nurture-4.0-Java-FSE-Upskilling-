import java.util.*;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int target = new Random().nextInt(100) + 1;
        while (true) {
            int guess = scanner.nextInt();
            if (guess < target) {
                System.out.println("Too low");
            } else if (guess > target) {
                System.out.println("Too high");
            } else {
                System.out.println("Correct");
                break;
            }
        }
        scanner.close();
    }
}
