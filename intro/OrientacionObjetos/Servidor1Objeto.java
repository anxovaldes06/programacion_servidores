package OrientacionObjetos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor1Objeto {

    public static final int PUERTO = 6000;

    public static int suma(int edad, int cantidad) {
        return edad + cantidad;
    }

    public static void main(String[] args) {
        System.out.println("Iniciando servidor en el puerto " + PUERTO + "...");

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Esperando al cliente...");

            try (Socket cliente = servidor.accept();
                 ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
                 ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream())) {

                outObjeto.flush();
                System.out.println("Cliente conectado desde: " + cliente.getInetAddress());

                Persona datoRecibido = (Persona) inObjeto.readObject();
                System.out.println("Recibo original: " + datoRecibido.getNombre() + "*" + datoRecibido.getEdad());

                String nombreMayus = datoRecibido.getNombre().toUpperCase();
                int edadSumada = suma(datoRecibido.getEdad(), 5);

                datoRecibido.setNombre(nombreMayus);
                datoRecibido.setEdad(edadSumada);

                outObjeto.writeObject(datoRecibido);
                outObjeto.flush();
                System.out.println("Envio modificado: " + datoRecibido.getNombre() + "*" + datoRecibido.getEdad());
            }

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}