package CalculoAlquileres;

import java.io.Serializable;

public class Casa implements Serializable {
    private static final long serialVersionUID = 1L;

    private int num_Habitaciones;
    private int num_Baños;
    private boolean tiene_trastero;
    private boolean tiene_garaje;

    public Casa(int num_Habitaciones, int num_Baños, boolean tiene_trastero , boolean tiene_garaje) {
        this.num_Habitaciones = num_Habitaciones;
        this.num_Baños = num_Baños;
        this.tiene_trastero = tiene_trastero;
        this.tiene_garaje = tiene_garaje;
    }

    

    public int getNumHabitaciones() {
        return num_Habitaciones;
    }

    public void setNumHabitaciones(int num_Habitaciones) {
        this.num_Habitaciones = num_Habitaciones;
    }

    public int getNumBaños() {
        return num_Baños;
    }

    public void setNumBaños(int num_Baños) {
        this.num_Baños = num_Baños;
    }

    public boolean getTieneTrastero() {
        return tiene_trastero;
    }

    public void setTieneTrastero(boolean tiene_trastero) {
        this.tiene_trastero = tiene_trastero;
    }

    public boolean getTieneGaraje() {
        return tiene_garaje;
    }

    public void setTieneGaraje(boolean tiene_garaje) {
        this.tiene_garaje = tiene_garaje;
    }
}