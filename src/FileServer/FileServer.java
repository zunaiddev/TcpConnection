package FileServer;

import java.io.IOException;
import java.net.ServerSocket;

public class FileServer {
    static void main() throws IOException {
        ServerSocket socket = new ServerSocket(6000);
        IO.println("Waiting for client on port 6000");

        socket.accept();

        socket.close();
    }
}