package CertificadoNotas;

import java.io.Serializable;

public class Asignatura implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int curso;
    private double nota;

    public Asignatura(String nombre, int curso, double nota) {
        this.nombre = nombre;
        this.curso = curso;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCurso() {
        return curso;
    }

    public double getNota() {
        return nota;
    }
}