import java.util.*;

public class HashMapExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Map<Integer,String> map = new HashMap<>();
        for (int i = 0; i < n; i++) map.put(scanner.nextInt(), scanner.next());
        int lookup = scanner.nextInt();
        System.out.println(map.getOrDefault(lookup, "Not found"));
        scanner.close();
    }
}
