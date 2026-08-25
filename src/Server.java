import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public Server(int port) {
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server Started");
            System.out.println("Waiting for connection...");

            Socket socket = serverSocket.accept();
            System.out.println("Connection Accepted");

            DataInputStream input = new DataInputStream(new BufferedInputStream(socket.getInputStream()));

            String line = "";
            while(!line.equals("exit")){
                line = input.readUTF();
                System.out.println(line);
            }

            System.out.println("Closing connection");
            socket.close();
            input.close();
            System.out.println("Connection Closed");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main() {
        Server server = new Server(5000);
    }
}
