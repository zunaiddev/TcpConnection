package FileClient;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileClient {
    static void main() throws IOException {
        Socket socket = new Socket("localhost", 6000);
        System.out.println("Client Connected");

        OutputStream os = socket.getOutputStream();

        os.write(Files.readAllBytes(Path.of("test.txt")));

        socket.close();
    }
}
