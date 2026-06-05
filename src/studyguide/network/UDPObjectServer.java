package studyguide.network;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

import studyguide.objects.Person;

/**
 * UDP server that receives a serialized Person object.
 *
 * Run this class first, then run UDPObjectClient.
 */
public class UDPObjectServer {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket(7778);

        /*
         * UDP receives bytes. Serialization lets those bytes represent an object.
         */
        byte[] buffer = new byte[4096];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        System.out.println("UDPObjectServer waiting on port 7778...");
        socket.receive(packet);

        /*
         * ObjectInputStream rebuilds the Person object from the packet bytes.
         */
        ByteArrayInputStream byteInput = new ByteArrayInputStream(packet.getData(), 0, packet.getLength());
        ObjectInputStream objectInput = new ObjectInputStream(byteInput);
        Person person = (Person) objectInput.readObject();

        System.out.println("UDPObjectServer received serialized Person: " + person);
        socket.close();
    }
}

