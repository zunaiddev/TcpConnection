void main() throws IOException {
    ServerSocket serverSocket = new ServerSocket(5000);
    System.out.println("Waiting for client...");

    System.out.println(serverSocket);

    Socket socket = serverSocket.accept();
    System.out.println("Client Connected");

    BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

    String message;
    while ((message = input.readLine()) != null) {
        System.out.println(message);

        if (message.equals("exit")) break;
    }

    socket.close();
    serverSocket.close();
}