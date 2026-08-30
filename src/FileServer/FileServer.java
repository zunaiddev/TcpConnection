package FileServer;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileServer {
    static void main() throws IOException {
        ServerSocket socket = new ServerSocket(6000);
        IO.println("Waiting for client on port 6000");

        Socket s = socket.accept();

        InputStream stream = s.getInputStream();

        Files.copy(stream, Path.of("test.txt"));

        socket.close();
    }
}