package multicastFechaHora;

import java.io.*;
import java.net.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Servidor {

    private static volatile String cadena = "";

public static String obtenerHoraActual() {
    LocalDateTime fechaHoraActual = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    return fechaHoraActual.format(formatter);
}

    public static void main(String args[]) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        MulticastSocket ms = new MulticastSocket();
        int Puerto = 12345;
        InetAddress grupo = InetAddress.getByName("225.0.0.1");
        String avisoSalida = "¿Quieres salir? y/n ";

        Thread hiloHora = new Thread(() -> {
            try {
                while (!ms.isClosed()) {
                    cadena = obtenerHoraActual();
                    DatagramPacket paquete = new DatagramPacket(
                            cadena.getBytes(), cadena.length(), grupo, Puerto);
                    ms.send(paquete);

                    System.out.println("\nFecha y hora : " + cadena);
                    System.out.println(avisoSalida);


                    Thread.sleep(15000);
                }
            } catch (Exception e) {
            }
        });

        hiloHora.setDaemon(true);
        hiloHora.start();

        String entrada = "";
        while (!entrada.trim().equals("y")) {
            entrada = in.readLine();
            if (entrada == null) break;

            if (entrada.trim().equals("y")) {
                cadena = "y";
                DatagramPacket paquete = new DatagramPacket(
                        cadena.getBytes(), cadena.length(), grupo, Puerto);
                ms.send(paquete);
                break;
            }
        }

        ms.close();
        System.out.println("Socket cerrado...");
    }
}