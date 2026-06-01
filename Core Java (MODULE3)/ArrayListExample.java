import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        List<String> names = new ArrayList<>();
        for (int i = 0; i < n; i++) names.add(scanner.nextLine());
        for (String name : names) System.out.println(name);
        scanner.close();
    }
}
