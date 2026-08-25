import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {

    public Client(int port) {
        try{
            Socket socket = new Socket(InetAddress.getLocalHost(), port);
            System.out.println("Connected to " + socket.getInetAddress() + ":" + socket.getLocalPort());

            DataInputStream input = new DataInputStream(System.in);
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            String line = "";

            while(!line.equals("exit")){
                line = input.readLine();
                output.writeUTF(line);
            }

            input.close();
            output.close();
            socket.close();
            System.out.println("Client closed");
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    static void main() {
        Client client = new Client(5000);
    }
}
