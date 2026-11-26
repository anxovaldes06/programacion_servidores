package OrientacionObjetos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Cliente1Objeto {

    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 6000;

        System.out.println("PROGRAMA CLIENTE INICIADO....");

        try (Scanner sc = new Scanner(System.in);
             Socket cliente = new Socket(host, puerto);
             ObjectOutputStream outObjeto = new ObjectOutputStream(cliente.getOutputStream());
             ObjectInputStream inObjeto = new ObjectInputStream(cliente.getInputStream())) {

            outObjeto.flush();

            Persona dato = new Persona();
            System.out.print("Introduzca nombre persona: ");
            String nombre = sc.nextLine();
            dato.setNombre(nombre);

            System.out.print("Introduzca edad persona: ");
            int edad = sc.nextInt();
            dato.setEdad(edad);

            outObjeto.writeObject(dato);
            outObjeto.flush();
            System.out.println("Envio: " + dato.getNombre() + "*" + dato.getEdad());

            Persona datoServicio = (Persona) inObjeto.readObject();
            System.out.println("Recibo: " + datoServicio.getNombre() + "*" + datoServicio.getEdad());

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error en el cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}