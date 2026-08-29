void main() throws IOException {
    Scanner scanner = new Scanner(System.in);
    Socket socket = new Socket("localhost", 5000);

    System.out.println("Connected to " + socket.getInetAddress().getHostName());

    OutputStream output = socket.getOutputStream();

    while (true) {
        System.out.print("Enter your message: ");
        String message = scanner.nextLine() + "\n";

        output.write(message.getBytes());

        if (message.equals("exit")) break;
    }

    socket.close();
}
