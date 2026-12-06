package es.us.dp1.boletin.ej4;

// TODO anotación jpatterns
public class EntrenadorPersonal extends ExtraCuota {

    public EntrenadorPersonal(Cuota cuota, int sesiones) {
        super(cuota);
    }

    @Override public double precio() { throw new UnsupportedOperationException("TODO"); }
    @Override public String descripcion() { throw new UnsupportedOperationException("TODO"); }
}
