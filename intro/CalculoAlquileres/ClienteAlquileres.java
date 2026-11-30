package CalculoAlquileres;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClienteAlquileres {

    public static final String HOST = "localhost";
    public static final int PUERTO = 6000;
    public static final int NUM_CASAS = 4;

    public static void main(String[] args) {
        System.out.println("CLIENTE INICIADO....");

        try (Scanner sc = new Scanner(System.in);
             Socket cliente = new Socket(HOST, PUERTO);
             ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
             ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream())) {

            outObjeto.flush();

            for (int i = 1; i <= NUM_CASAS; i++) {
                System.out.println("\n--- Casa " + i + " ---");

                System.out.print("Introduzca número de habitaciones: ");
                int habitaciones = sc.nextInt();

                System.out.print("Introduzca número de baños: ");
                int banos = sc.nextInt();

                System.out.print("¿Tiene trastero? (true/false): ");
                boolean tieneTrastero = sc.nextBoolean();

                Casa casa = new Casa(habitaciones, banos, tieneTrastero);
                outObjeto.writeObject(casa);
                outObjeto.flush();
            }

            String respuestaServidor = (String) inObjeto.readObject();
            System.out.println("\n--- Respuesta del servidor ---");
            System.out.println(respuestaServidor);

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error en el cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}