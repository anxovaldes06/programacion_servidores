package multicastFechaHora;

import java.net.*;
import java.util.Enumeration;

public class Cliente {

    private static boolean tieneDireccionIPv4(NetworkInterface ni) {
        Enumeration<InetAddress> direcciones = ni.getInetAddresses();
        while (direcciones.hasMoreElements()) {
            if (direcciones.nextElement() instanceof Inet4Address) {
                return true;
            }
        }
        return false;
    }

    private static NetworkInterface buscarInterfazMulticast() throws SocketException {
        NetworkInterface loopbackIPv4 = null;
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();

        while (interfaces.hasMoreElements()) {
            NetworkInterface ni = interfaces.nextElement();
            if (!ni.isUp() || !ni.supportsMulticast() || !tieneDireccionIPv4(ni)) {
                continue;
            }
            if (ni.isLoopback()) {
                if (loopbackIPv4 == null) {
                    loopbackIPv4 = ni;
                }
                continue;
            }
            return ni;
        }
        return loopbackIPv4;
    }

    public static void main(String args[]) throws Exception {
        int Puerto = 12345;
        MulticastSocket ms = new MulticastSocket(Puerto);
        InetAddress grupo = InetAddress.getByName("225.0.0.1");
        SocketAddress direccionGrupo = new InetSocketAddress(grupo, Puerto);
        NetworkInterface interfazRed = buscarInterfazMulticast();

        ms.joinGroup(direccionGrupo, interfazRed);

        String cadena = "";
        byte[] buf = new byte[1000];

        while (!cadena.equals("y")) {
            DatagramPacket paquete = new DatagramPacket(buf, buf.length);
            ms.receive(paquete);
            cadena = new String(paquete.getData(), 0, paquete.getLength()).trim();

            if (!cadena.equals("y")) {
                System.out.println("Hora recibida: " + cadena);
            }
        }

        ms.leaveGroup(direccionGrupo, interfazRed);
        ms.close();
        System.out.println("Socket cerrado...");
    }
}