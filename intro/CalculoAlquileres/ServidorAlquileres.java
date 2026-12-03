package CalculoAlquileres;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorAlquileres {

    public static void main(String[] args) {
        Logica logica = new Logica();

        try (ServerSocket servidor = new ServerSocket(6000)) {
            logica.listar("Esperando cliente...");

            try (Socket cliente = servidor.accept();
                 ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
                 ObjectInputStream in = new ObjectInputStream(cliente.getInputStream())) {

                out.flush();
                String resumen = "";
                int total = 0;

                for (int i = 1; i <= 4; i++) {
                    Casa casa = logica.recibirCasa(in);
                    int valor = logica.calcularAlquiler(casa);
                    total += valor;

                    String linea = logica.formatearValoracion(i, casa, valor);
                    logica.listar(linea);
                    resumen = resumen + linea + "\n";
                }

                resumen = resumen + "Total de los alquileres de las casas: " + total + "$";
                out.writeObject(resumen);
                out.flush();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}