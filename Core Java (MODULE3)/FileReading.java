import java.nio.file.*;
import java.io.*;

public class FileReading {
    public static void main(String[] args) throws IOException {
        String content = Files.readString(Path.of("output.txt"));
        System.out.println(content);
    }
}
