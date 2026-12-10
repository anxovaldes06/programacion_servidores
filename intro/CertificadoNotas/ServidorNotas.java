package CertificadoNotas;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorNotas {

    public static void main(String[] args) {
        System.out.println("Servidor esperando notas en el puerto 6000...");

        try {
            ServerSocket servidor = new ServerSocket(6000);
            Socket cliente = servidor.accept();

            ObjectInputStream in = new ObjectInputStream(cliente.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());

            int cantidad = in.readInt();
            ArrayList<Asignatura> asignaturas = new ArrayList<>();
            for (int i = 0; i < cantidad; i++) {
                Asignatura a = (Asignatura) in.readObject();
                asignaturas.add(a);
            }

            String boletin = LogicaServidor.generarBoletin(asignaturas);

            out.writeObject(boletin);
            out.flush();

            cliente.close();
            servidor.close();
        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}