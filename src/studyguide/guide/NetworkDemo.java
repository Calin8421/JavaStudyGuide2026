package studyguide.guide;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import studyguide.objects.Address;
import studyguide.objects.Person;

/** Demonstrates TCP, UDP, and object serialization over TCP. */
public class NetworkDemo {
    public static void run() throws Exception {
        StudyPrinter.section("NETWORK PROGRAMMING: TCP + UDP + OBJECTS");

        demonstrateTcp();
        demonstrateUdp();
        demonstrateSerializedObjectOverTcp();
    }

    private static void demonstrateTcp() throws Exception {
        System.out.println("\n[1] TCP = reliable connection-oriented communication");

        ServerSocket server = new ServerSocket(0);
        final int port = server.getLocalPort();

        /*
         * LOOK HERE:
         * ServerSocket waits for a client connection with accept().
         */
        Thread serverThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try (Socket socket = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    String message = in.readLine();
                    out.println("echo:" + message);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
        serverThread.start();

        /*
         * LOOK HERE:
         * Socket connects to the server, sends text, and reads a text response.
         */
        try (Socket client = new Socket("localhost", port);
             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            out.println("hello tcp");
            System.out.println("Client sent 'hello tcp'; server replied: " + in.readLine());
        }

        server.close();
        serverThread.join();
        System.out.println("Main idea: TCP is good when messages must arrive in order and reliably.");
    }

    private static void demonstrateUdp() throws Exception {
        System.out.println("\n[2] UDP = packet/datagram communication");

        DatagramSocket server = new DatagramSocket(0);
        final int port = server.getLocalPort();

        /*
         * LOOK HERE:
         * UDP uses DatagramPacket, not a connected stream.
         */
        Thread serverThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    byte[] buffer = new byte[128];
                    DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                    server.receive(request);

                    byte[] response = "echo:hello udp".getBytes(StandardCharsets.UTF_8);
                    DatagramPacket reply = new DatagramPacket(
                            response,
                            response.length,
                            request.getAddress(),
                            request.getPort());
                    server.send(reply);
                } catch (IOException ex) {
                    ex.printStackTrace();
                } finally {
                    server.close();
                }
            }
        });
        serverThread.start();

        try (DatagramSocket client = new DatagramSocket()) {
            byte[] message = "hello udp".getBytes(StandardCharsets.UTF_8);
            client.send(new DatagramPacket(message, message.length, InetAddress.getByName("localhost"), port));

            byte[] responseBuffer = new byte[128];
            DatagramPacket response = new DatagramPacket(responseBuffer, responseBuffer.length);
            client.receive(response);
            System.out.println("Client sent UDP packet; server packet reply: "
                    + new String(response.getData(), 0, response.getLength(), StandardCharsets.UTF_8));
        }

        serverThread.join();
        System.out.println("Main idea: UDP is lighter, but does not guarantee delivery like TCP.");
    }

    private static void demonstrateSerializedObjectOverTcp() throws Exception {
        System.out.println("\n[3] OBJECTS OVER TCP = ObjectOutputStream + ObjectInputStream");

        ServerSocket server = new ServerSocket(0);
        final int port = server.getLocalPort();

        Thread serverThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try (Socket socket = server.accept();
                     ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                     ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {
                    /*
                     * LOOK HERE:
                     * The server reads a serialized Person object from the socket.
                     */
                    Person received = (Person) in.readObject();
                    out.writeObject(new Person(received.getId(), received.getName() + " received", received.getAddress()));
                } catch (IOException ex) {
                    ex.printStackTrace();
                } catch (ClassNotFoundException ex) {
                    ex.printStackTrace();
                }
            }
        });
        serverThread.start();

        try (Socket client = new Socket("localhost", port);
             ObjectOutputStream out = new ObjectOutputStream(client.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(client.getInputStream())) {
            /*
             * LOOK HERE:
             * The client writes a Person object instead of plain text.
             */
            out.writeObject(new Person(99, "TCP Object", new Address()));
            System.out.println("Client sent Person id=99; server returned: " + in.readObject());
        }

        server.close();
        serverThread.join();
        System.out.println("Main idea: serialized objects can be transmitted through TCP streams.");
    }
}

