package studyguide.network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

/**
 * UDP server in the classic two-class exam structure.
 *
 * Run this class first. It blocks at socket.receive(packet) until a UDP client
 * sends a packet to port 7777.
 */
public class UDPServer {
    public static void main(String[] args) throws IOException {
        /*
         * Server binds to a fixed port. The client must send to this port.
         */
        DatagramSocket socket = new DatagramSocket(7777);

        /*
         * Buffer stores the raw bytes received from the UDP packet.
         */
        byte[] buffer = new byte[1024];

        /*
         * DatagramPacket wraps the buffer. receive(packet) fills it with data.
         */
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        System.out.println("UDPServer waiting on port 7777...");
        socket.receive(packet);

        String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
        System.out.println("UDPServer received: " + message);

        socket.close();
    }
}

