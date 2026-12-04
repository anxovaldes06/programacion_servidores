package TicketCarritoCompra;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClienteProducto {

    public static void main(String[] args) throws Exception {
        ArrayList<Producto> carrito = Producto.generarCarritoCompra();
        Producto.mostrarInfo(carrito);

        Socket cliente = new Socket("localhost", 6000);
        ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(cliente.getInputStream());

        out.writeInt(carrito.size());
        for (Producto p : carrito) {
            out.writeObject(p);
        }
        out.flush();

        String ticket = (String) in.readObject();
        System.out.println("\n" + ticket);

        cliente.close();
    }
}