package CalculoAlquileres;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorAlquileres {

    public static final int PUERTO = 6000;
    public static final int NUM_CASAS = 4;

    public static int calcularAlquiler(Casa casa) {
        int total = casa.getNumHabitaciones() * 75 + casa.getNumBaños() * 50;
        if (casa.getTieneTrastero()) {
            total += 100;
        }
        return total;
    }

    public static String formatearValoracion(Casa casa, int valor) {
        String textoTrastero = casa.getTieneTrastero() ? "con trastero" : "sin trastero";
        return "El alquiler de la casa con " + casa.getNumHabitaciones() + " habitaciones, "
                + casa.getNumBaños() + " baño y " + textoTrastero + " vale: " + valor + "$";
    }

    public static void main(String[] args) {
        System.out.println("Iniciando servidor TCP en el puerto " + PUERTO + "...");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Esperando al cliente...");

            try (Socket cliente = servidor.accept();
                 ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
                 ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream())) {

                outObjeto.flush();
                System.out.println("Cliente conectado desde: " + cliente.getInetAddress());

                String resumen = "";
                int totalAlquileres = 0;

                for (int i = 1; i <= NUM_CASAS; i++) {
                    Casa casaRecibida = (Casa) inObjeto.readObject();
                    int valorCasa = calcularAlquiler(casaRecibida);
                    totalAlquileres += valorCasa;

                    String linea = "Casa " + i + " -> " + formatearValoracion(casaRecibida, valorCasa);
                    System.out.println(linea);

                    resumen = resumen + linea + "\n";
                }

                resumen = resumen + "Total de los alquileres de las casas: " + totalAlquileres + "$";

                outObjeto.writeObject(resumen);
                outObjeto.flush();
                System.out.println("Valoraciones enviadas al cliente. Total: " + totalAlquileres + "$");
            }

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}