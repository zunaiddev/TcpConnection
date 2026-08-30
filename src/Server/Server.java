package Server;

import Helper.IncomingMessageReader;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class Server {
    private final int PORT;
    private final Scanner scanner;

    public Server() {
        this.PORT = Integer.parseInt(System.getenv("PORT"));
        scanner = new Scanner(System.in);
    }

    public void start() throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Waiting for client...");

        Socket socket = serverSocket.accept();
        System.out.println("Client Connected");

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter output = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        Thread thread = new Thread(IncomingMessageReader.read(input, "CLIENT"));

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
