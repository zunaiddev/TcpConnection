package Client;

import Helper.IncomingMessageReader;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

class Client {
    private final int PORT;

    public Client() {
        this.PORT = Integer.parseInt(System.getenv("PORT"));
    }

    public void start() throws IOException {
        Scanner scanner = new Scanner(System.in);
        Socket socket = new Socket("localhost", PORT);

        System.out.println("Connected to " + socket.getInetAddress().getHostName());

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter output = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        Thread thread = new Thread(IncomingMessageReader.read(input, "SERVER"));

        thread.start();

        while (true) {
            String message = scanner.nextLine();

            output.write(message);
            output.newLine();
            output.flush();

            if (message.equals("exit")) break;
        }

        socket.close();
    }
}
