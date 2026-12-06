package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.Decorator
public abstract class ExtraCuota implements Cuota {

    protected final Cuota cuota;

    protected ExtraCuota(Cuota cuota) {
        if (cuota == null)
            throw new IllegalArgumentException("Un extra necesita una cuota a la que decorar");
        this.cuota = cuota;
    }

    @Override
    public double precio() { return cuota.precio(); }

    @Override
    public String descripcion() { return cuota.descripcion(); }

    public Cuota getCuota() { return cuota; }
}
