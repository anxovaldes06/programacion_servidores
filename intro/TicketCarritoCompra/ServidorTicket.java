package TicketCarritoCompra;

import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServidorTicket {

    public static void main(String[] args) throws Exception {
        ServerSocket servidor = new ServerSocket(6000);
        System.out.println("Servidor esperando cliente...");

        Socket cliente = servidor.accept();
        ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(cliente.getInputStream());

        int totalProductos = in.readInt();
        ArrayList<Producto> carrito = new ArrayList<>();

        for (int i = 0; i < totalProductos; i++) {
            carrito.add((Producto) in.readObject());
        }

        String ticket = LogicaTicket.generarTicket(carrito, LogicaTicket.IVA);
        out.writeObject(ticket);

        cliente.close();
        servidor.close();
    }
}