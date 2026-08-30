package FileClient;

import java.io.IOException;
import java.net.Socket;

public class FileClient {
    static void main() throws IOException {
        Socket socket = new Socket("localhost", 6000);
        System.out.println("Client Connected");

        socket.close();
    }
}
