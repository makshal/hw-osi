package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
    public static void main(String[] args) throws IOException {

        System.out.println("server started");
        int port = 8091;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            try (Socket clientSocket = serverSocket.accept();
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                System.out.printf("New connection accepted. Port: %d%n", clientSocket.getPort());

                out.println("What is your name?");

                final String name = in.readLine();

                out.println("Are you child? (yes/no)");

                final String answerByChild = in.readLine();

                String message = switch (answerByChild) {
                    case "yes" -> "Welcome to the kids area, %s! Let's play!";
                    case "no" -> "Welcome to the adult zone, %s! Have a good rest, or a good working day!";
                    default -> "%s, WRONG!";
                };

                out.println(String.format(message, name));
            }
        }

    }
}
