package multicast;

import java.net.*;

public class Cliente {

    public static void main(String args[]) throws Exception {
        int Puerto = 12345;
        MulticastSocket ms = new MulticastSocket(Puerto);
        InetAddress grupo = InetAddress.getByName("225.0.0.1");
        SocketAddress direccionGrupo = new InetSocketAddress(grupo, Puerto);
        NetworkInterface interfazRed = NetworkInterface.getByInetAddress(grupo);

        ms.joinGroup(direccionGrupo, interfazRed);
        String msg = "";
        byte[] buf = new byte[1000];

        while (!msg.trim().equals("salir")) {
            DatagramPacket paquete = new DatagramPacket(buf, buf.length);
            ms.receive(paquete);
            msg = new String(paquete.getData());
            System.out.println("Recibo: " + msg.trim());
        }
        ms.leaveGroup(direccionGrupo, interfazRed);
        ms.close();
        System.out.println("Socket cerrado...");
    }
}