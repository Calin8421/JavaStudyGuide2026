package studyguide.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP server in the classic two-class exam structure.
 *
 * Run this class first. It blocks at server.accept() until a TCP client connects
 * to port 8888.
 */
public class TCPServer {
    public static void main(String[] args) throws IOException {
        /*
         * ServerSocket listens for TCP connections on a fixed port.
         */
        ServerSocket server = new ServerSocket(8888);
        System.out.println("TCPServer waiting on port 8888...");

        /*
         * accept() blocks until a client connects.
         */
        Socket socket = server.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String message = in.readLine();
        System.out.println("TCPServer received: " + message);
        out.println("Server echo: " + message);

        socket.close();
        server.close();
    }
}

