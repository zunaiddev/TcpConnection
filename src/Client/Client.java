package Client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

class Client {
    public void start() throws IOException {
        Scanner scanner = new Scanner(System.in);
        Socket socket = new Socket("localhost", 5000);

        System.out.println("Connected to " + socket.getInetAddress().getHostName());

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter output = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        Thread thread = new Thread(() -> {
            try {
                String message;

                while ((message = input.readLine()) != null) {
                    System.out.println("Server: " + message);

                    if (message.equals("exit")) break;
                }
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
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
    }
}
