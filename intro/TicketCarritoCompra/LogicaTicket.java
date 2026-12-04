package TicketCarritoCompra;

import java.util.ArrayList;
import java.util.Locale;

public class LogicaTicket {

    public static final double IVA = 0.21; 

    public static double calcularSubtotal(ArrayList<Producto> carrito) {
        if (carrito == null || carrito.isEmpty()) {
            return 0.0;
        }
        double subtotal = 0.0;
        for (Producto p : carrito) {
            subtotal += p.getPrecio() * p.getUnidades();
        }
        return subtotal;
    }

    public static double calcularIva(double subtotal, double tasaIva) {
        return subtotal * tasaIva;
    }

    public static double calcularTotalConIva(ArrayList<Producto> carrito, double tasaIva) {
        double subtotal = calcularSubtotal(carrito);
        return subtotal + calcularIva(subtotal, tasaIva);
    }

    public static String generarTicket(ArrayList<Producto> carrito, double tasaIva) {
        if (carrito == null || carrito.isEmpty()) {
            return "=== TICKET DE COMPRA ===\nCarrito vacío.\nTOTAL: 0,00 €";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("========== TICKET DE COMPRA ==========\n");

        for (Producto p : carrito) {
            double importeLinea = p.getPrecio() * p.getUnidades();
            sb.append(String.format(
                    Locale.US,
                    "%-18s | %2d ud x %6.2f € = %7.2f € %n",
                    p.getNombre(),
                    p.getUnidades(),
                    p.getPrecio(),
                    importeLinea));
        }

        double subtotal = calcularSubtotal(carrito);
        double iva = calcularIva(subtotal, tasaIva);
        double total = subtotal + iva;

        sb.append("--------------------------------------\n");
        sb.append(String.format(Locale.US, "Subtotal:          %7.2f € %n", subtotal));
        sb.append(String.format(Locale.US, "IVA (%.0f%%):          %7.2f € %n", tasaIva * 100, iva));
        sb.append(String.format(Locale.US, "TOTAL A PAGAR:     %7.2f € %n", total));
        sb.append("======================================");

        return sb.toString();
    }
}