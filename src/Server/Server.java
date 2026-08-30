package Server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class Server {
    public void start() throws IOException {
        Scanner scanner = new Scanner(System.in);
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        System.out.println(serverSocket);

        Socket socket = serverSocket.accept();
        System.out.println("Client Connected");

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter output = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        Thread thread = new Thread(() -> {
            try {
                String message;

                while ((message = input.readLine()) != null) {
                    System.out.println("Client: " + message);

                    if (message.equals("exit")) break;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Client Disconnected");
            }

        });

        thread.start();

        while (true) {
            String message = scanner.nextLine();

            output.write(message);

            output.newLine();
            output.flush();

            if (message.equals("exit")) break;
        }

        socket.close();
        serverSocket.close();
    }
}
