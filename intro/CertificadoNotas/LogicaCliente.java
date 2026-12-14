package CertificadoNotas;

import java.util.ArrayList;
import java.util.Scanner;

public class LogicaCliente {

    public static ArrayList<Asignatura> recopilarNotas() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Asignatura> lista = new ArrayList<>();

        String[] asig1DAM = {
            "Sistemas Informáticos",
            "Bases de Datos",
            "Programación",
            "Lenguajes de Marcas",
            "Entornos de Desarrollo",
            "IPE I"
        };

        String[] asig2DAM = {
            "Acceso a Datos",
            "Desarrollo de Interfaces",
            "Programación Multimedia",
            "Programación de Servicios",
            "Sistemas de Gestión Empresarial",
            "IPE II"
        };

        System.out.println("=== INTRODUCE LAS NOTAS DE 1º DAM ===");
        for (int i = 0; i < asig1DAM.length; i++) {
            System.out.print(asig1DAM[i] + ": ");
            double nota = Double.parseDouble(sc.nextLine().replace(",", "."));
            lista.add(new Asignatura(asig1DAM[i], 1, nota));
        }

        System.out.println("\n=== INTRODUCE LAS NOTAS DE 2º DAM ===");
        for (int i = 0; i < asig2DAM.length; i++) {
            System.out.print(asig2DAM[i] + ": ");
            double nota = Double.parseDouble(sc.nextLine().replace(",", "."));
            lista.add(new Asignatura(asig2DAM[i], 2, nota));
        }
        sc.close();
        return lista;
    }
    
}