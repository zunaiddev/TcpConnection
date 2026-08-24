import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public class Client {
    public Client() throws IOException {
        try(Socket socket = new Socket("localhost", 52741)){
            InputStream in = socket.getInputStream();
            System.out.println("Connected to " + socket.getInetAddress().getHostName());

            System.out.println("Reading");
            System.out.println(in.read());
            System.out.println("Done");
        }
    }
}
