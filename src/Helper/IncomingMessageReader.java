package Helper;

import java.io.BufferedReader;
import java.io.IOException;

public class IncomingMessageReader {
    public static Runnable read(BufferedReader input, final String TAG) {
        return () -> {
            try {
                String line;

                while ((line = input.readLine()) != null) {
                    System.out.println("[" + TAG + "] " + line);

                    if (line.equalsIgnoreCase("exit")) {
                        System.out.println("Exiting...");
                        System.exit(1);
                    }
                }
            } catch (IOException e) {
                System.out.println("Unable to read from input stream");
            }
        };
    }
}