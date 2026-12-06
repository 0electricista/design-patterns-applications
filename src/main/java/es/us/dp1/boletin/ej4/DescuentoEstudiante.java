package es.us.dp1.boletin.ej4;

// TODO anotación jpatterns
public class DescuentoEstudiante extends ExtraCuota {

    public DescuentoEstudiante(Cuota cuota) {
        super(cuota);
    }

    @Override public double precio() { throw new UnsupportedOperationException("TODO"); }
    @Override public String descripcion() { throw new UnsupportedOperationException("TODO"); }
}
