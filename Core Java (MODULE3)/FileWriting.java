import java.nio.file.*;
import java.io.*;
import java.util.*;

public class FileWriting {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        Files.writeString(Path.of("output.txt"), text);
        scanner.close();
        System.out.println("Written");
    }
}
