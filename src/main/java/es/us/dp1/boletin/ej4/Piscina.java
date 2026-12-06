package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteDecorator
public class Piscina extends ExtraCuota {

    public Piscina(Cuota cuota) { super(cuota); }

    @Override public double precio() { return super.precio() + 12.0; }
    @Override public String descripcion() { return super.descripcion() + ", piscina"; }
}
