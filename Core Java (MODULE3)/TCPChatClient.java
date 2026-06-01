import java.net.*;
import java.io.*;

public class TCPChatClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost",5000); BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())); PrintWriter out = new PrintWriter(socket.getOutputStream(), true); BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = stdin.readLine()) != null) {
                out.println(line);
                System.out.println(in.readLine());
            }
        }
    }
}
