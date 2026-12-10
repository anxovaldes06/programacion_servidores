package CertificadoNotas;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteAlumno {

    public static void main(String[] args) {
        ArrayList<Asignatura> asignaturas = LogicaCliente.recopilarNotas();

        try {
            Socket cliente = new Socket("localhost", 6000);
            ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(cliente.getInputStream());

            out.writeInt(asignaturas.size());
            for (int i = 0; i < asignaturas.size(); i++) {
                out.writeObject(asignaturas.get(i));
            }
            out.flush();

            String resultado = (String) in.readObject();
            System.out.println("\n" + resultado);

            cliente.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}