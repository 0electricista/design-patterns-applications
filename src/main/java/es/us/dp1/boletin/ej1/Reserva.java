package es.us.dp1.boletin.ej1;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;
import org.jpatterns.gof.PrototypePattern;

@BuilderPattern.Product
@PrototypePattern.ConcretePrototype
public class Reserva implements Cloneable {

    public static final double PRECIO_EXTRA = 15.0;

    private String cliente;
    private TipoHabitacion habitacion;
    private Regimen regimen;
    private int noches;
    private List<String> extras = new ArrayList<>();

    public double precioTotal() {
        return noches * (habitacion.getPrecioNoche() + regimen.getSuplementoNoche())
                + PRECIO_EXTRA * extras.size();
    }

    /** Copia profunda: la lista de extras de la copia es OTRA lista. */
    @Override
    public Reserva clone() {
        try {
            Reserva copia = (Reserva) super.clone(); // copia superficial de todos los campos
            copia.extras = new ArrayList<>(extras);  // ...y arreglamos lo que es mutable
            return copia;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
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
