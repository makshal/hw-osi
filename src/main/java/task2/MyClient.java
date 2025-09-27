package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class MyClient {
    public static void main(String[] args) throws IOException {

        String host = "netology.homework";
        int port = 8091;

        try (Socket clientSocket = new Socket(host, port);
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

            Scanner scanner = new Scanner(System.in);


            final String textByServer1 = in.readLine();
            System.out.println(textByServer1);
            String myAnswer = scanner.nextLine();
            out.println(myAnswer);


            final String textByServer2 = in.readLine();
            System.out.println(textByServer2);
            myAnswer = scanner.nextLine();
            out.println(myAnswer);

            String resp = in.readLine();
            System.out.println(resp);

        }
    }
}
