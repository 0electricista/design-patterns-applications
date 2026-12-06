package es.us.dp1.boletin.ej1;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractReservaBuilder implements ReservaBuilder {

    private String cliente;
    private int noches;
    private final List<String> extras = new ArrayList<>();

    @Override
    public ReservaBuilder paraCliente(String cliente) {
        this.cliente = cliente;
        return this;
    }

    @Override
    public ReservaBuilder noches(int noches) {
        this.noches = noches;
        return this;
    }

    @Override
    public ReservaBuilder conExtra(String extra) {
        extras.add(extra);
        return this;
    }

    @Override
    public Reserva build() {
        if (cliente == null || cliente.isBlank())
            throw new IllegalStateException("La reserva necesita un cliente");
        if (noches < 1)
            throw new IllegalStateException("La reserva necesita al menos una noche");
        Reserva reserva = new Reserva();
        reserva.setCliente(cliente);
        reserva.setNoches(noches);
        reserva.setHabitacion(habitacion());
        reserva.setRegimen(regimen());
        reserva.getExtras().add(extraIncluido());
        reserva.getExtras().addAll(extras);
        return reserva;
    }

    // Lo que cambia de un builder concreto a otro
    protected abstract TipoHabitacion habitacion();
    protected abstract Regimen regimen();
    protected abstract String extraIncluido();
}
