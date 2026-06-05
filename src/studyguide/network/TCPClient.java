package studyguide.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP client in the classic two-class exam structure.
 *
 * Run TCPServer first, then run this class.
 */
public class TCPClient {
    public static void main(String[] args) throws IOException {
        /*
         * Socket connects to the server host and port.
         */
        Socket socket = new Socket("127.0.0.1", 8888);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

        String message = "I LOVE TCP";
        out.println(message);
        System.out.println("TCPClient sent: " + message);
        System.out.println("TCPClient received: " + in.readLine());

        socket.close();
    }
}

