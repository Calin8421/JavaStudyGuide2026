package studyguide.network;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

import studyguide.objects.Address;
import studyguide.objects.Person;

/**
 * UDP client that sends a serialized Person object.
 *
 * Run UDPObjectServer first, then run this class.
 */
public class UDPObjectClient {
    public static void main(String[] args) throws IOException {
        Person person = new Person(55, "UDP Serialized", new Address("Cluj", "Object Street"));

        /*
         * ObjectOutputStream serializes the Person object into a byte array.
         */
        ByteArrayOutputStream byteOutput = new ByteArrayOutputStream();
        ObjectOutputStream objectOutput = new ObjectOutputStream(byteOutput);
        objectOutput.writeObject(person);
        objectOutput.flush();

        byte[] data = byteOutput.toByteArray();

        /*
         * The serialized object bytes become the UDP packet payload.
         */
        DatagramSocket socket = new DatagramSocket();
        DatagramPacket packet = new DatagramPacket(
                data,
                data.length,
                InetAddress.getByName("127.0.0.1"),
                7778);

        socket.send(packet);
        System.out.println("UDPObjectClient sent serialized Person: " + person);

        socket.close();
    }
}

