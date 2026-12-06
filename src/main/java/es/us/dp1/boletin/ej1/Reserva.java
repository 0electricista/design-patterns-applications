package es.us.dp1.boletin.ej1;

import java.util.ArrayList;
import java.util.List;

// TODO anotaciones jpatterns (requisitos A y B)
public class Reserva {

    public static final double PRECIO_EXTRA = 15.0;

    private String cliente;
    private TipoHabitacion habitacion;
    private Regimen regimen;
    private int noches;
    private List<String> extras = new ArrayList<>();

    /** TODO A: noches * (precio por noche de la habitación + suplemento del régimen) + 15 € por extra. */
    public double precioTotal() {
        throw new UnsupportedOperationException("TODO");
    }

    /** TODO B: copia PROFUNDA (la lista de extras de la copia tiene que ser otra lista). */
    @Override
    public Reserva clone() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public TipoHabitacion getHabitacion() { return habitacion; }
    public void setHabitacion(TipoHabitacion habitacion) { this.habitacion = habitacion; }
    public Regimen getRegimen() { return regimen; }
    public void setRegimen(Regimen regimen) { this.regimen = regimen; }
    public int getNoches() { return noches; }
    public void setNoches(int noches) { this.noches = noches; }
    public List<String> getExtras() { return extras; }
}
