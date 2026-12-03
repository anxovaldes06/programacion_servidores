package CalculoAlquileres;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Logica {

    public Casa pedirCasa(Scanner sc, int numero) {
        System.out.println("\n--- Casa " + numero + " ---");
        System.out.print("Habitaciones: ");
        int habitaciones = sc.nextInt();
        System.out.print("Banos: ");
        int banos = sc.nextInt();
        System.out.print("Tiene trastero (true/false): ");
        boolean trastero = sc.nextBoolean();
        System.out.println("Tiene garaje (true/false):");
        boolean garaje = sc.nextBoolean();
        return new Casa(habitaciones, banos, trastero, garaje);
    }

    public int calcularAlquiler(Casa casa) {
        int total = casa.getNumHabitaciones() * 75 + casa.getNumBaños() * 50;
        if (casa.getTieneTrastero()) {
            total += 100;
        }
        if (casa.getTieneGaraje()) {
            total += 150;
        }
        return total;
    }

    public String formatearValoracion(int numero, Casa casa, int valor) {
        String trastero = casa.getTieneTrastero() ? "con trastero" : "sin trastero";
        String garaje = casa.getTieneGaraje() ? "con garaje" : "sin garaje";
        return "Casa " + numero + " -> El alquiler de la casa con " + casa.getNumHabitaciones()
                + " habitaciones, " + casa.getNumBaños() + " baño , " + trastero + " y " + garaje + " vale : " +valor+ " $ ";
    }

    public void listar(String texto) {
        System.out.println(texto);
    }

    public void enviarCasa(ObjectOutputStream out, Casa casa) throws IOException {
        out.writeObject(casa);
        out.flush();
    }

    public Casa recibirCasa(ObjectInputStream in) throws IOException, ClassNotFoundException {
        return (Casa) in.readObject();
    }
}