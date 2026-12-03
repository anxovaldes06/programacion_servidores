package CalculoAlquileres;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClienteAlquileres {

    public static void main(String[] args) {
        Logica logica = new Logica();

        try (Scanner sc = new Scanner(System.in);
             Socket cliente = new Socket("localhost", 6000);
             ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(cliente.getInputStream())) {

            out.flush();

            for (int i = 1; i <= 4; i++) {
                Casa casa = logica.pedirCasa(sc, i);
                logica.enviarCasa(out, casa);
            }

            String resumen = (String) in.readObject();
            logica.listar("\n--- Valoraciones ---");
            logica.listar(resumen);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}