package CertificadoNotas;

import java.util.ArrayList;

public class LogicaServidor {

    public static String generarBoletin(ArrayList<Asignatura> asignaturas) {
        double suma1 = 0;
        double suma2 = 0;
        int cant1 = 0;
        int cant2 = 0;

        for (int i = 0; i < asignaturas.size(); i++) {
            Asignatura a = asignaturas.get(i);
            if (a.getCurso() == 1) {
                suma1 += a.getNota();
                cant1++;
            } else {
                suma2 += a.getNota();
                cant2++;
            }
        }

        double media1 = (cant1 > 0) ? (suma1 / cant1) : 0.0;
        double media2 = (cant2 > 0) ? (suma2 / cant2) : 0.0;
        double mediaGlobal = (asignaturas.size() > 0) ? ((suma1 + suma2) / asignaturas.size()) : 0.0;

        media1 = Math.round(media1 * 100.0) / 100.0;
        media2 = Math.round(media2 * 100.0) / 100.0;
        mediaGlobal = Math.round(mediaGlobal * 100.0) / 100.0;

        return "--- BOLETÍN DE NOTAS ---\n" +
               "Media 1º DAM: " + media1 + "\n" +
               "Media 2º DAM: " + media2 + "\n" +
               "Media Global: " + mediaGlobal;
    }
}