import java.util.*;

public class ArraySumAndAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        int[] values = new int[count];
        int sum = 0;
        for (int i = 0; i < count; i++) {
            values[i] = scanner.nextInt();
            sum += values[i];
        }
        double average = count > 0 ? (double) sum / count : 0;
        System.out.println(sum);
        System.out.println(average);
        scanner.close();
    }
}
