import java.util.*;

public class StringReversal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        StringBuilder builder = new StringBuilder(text);
        System.out.println(builder.reverse().toString());
        scanner.close();
    }
}
