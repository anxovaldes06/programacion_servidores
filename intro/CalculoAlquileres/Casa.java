package CalculoAlquileres;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Casa implements Serializable {
    private static final long serialVersionUID = 1L;

    private int num_Habitaciones;
    private int num_Baños;
    private boolean tiene_trastero;

    public Casa(int num_Habitaciones, int num_Baños, boolean tiene_trastero) {
        super();
        this.num_Habitaciones = num_Habitaciones;
        this.num_Baños = num_Baños;
        this.tiene_trastero = tiene_trastero;
    }

    public Casa() {
        super();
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
}