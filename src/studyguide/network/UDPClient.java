package studyguide.network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

/**
 * UDP client in the classic two-class exam structure.
 *
 * Run UDPServer first, then run this class.
 */
public class UDPClient {
    public static void main(String[] args) throws IOException {
        /*
         * Client does not bind to the server port. It creates a socket used to
         * send a packet to the server address and port.
         */
        DatagramSocket socket = new DatagramSocket();

        String message = "I LOVE UDP";
        byte[] data = message.getBytes(StandardCharsets.UTF_8);

        /*
         * Packet needs data, data length, destination address, and destination port.
         */
        InetAddress address = InetAddress.getByName("127.0.0.1");
        DatagramPacket packet = new DatagramPacket(data, data.length, address, 7777);

        socket.send(packet);
        System.out.println("UDPClient sent: " + message);

        socket.close();
    }
}

