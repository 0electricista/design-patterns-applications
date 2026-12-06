package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteDecorator
public class EntrenadorPersonal extends ExtraCuota {

    private final int sesiones;

    public EntrenadorPersonal(Cuota cuota, int sesiones) {
        super(cuota);
        if (sesiones < 1)
            throw new IllegalArgumentException("Al menos una sesión");
        this.sesiones = sesiones;
    }

    @Override public double precio() { return super.precio() + 20.0 * sesiones; }
    @Override public String descripcion() {
        return super.descripcion() + ", entrenador personal (" + sesiones + " sesiones)";
    }
}
