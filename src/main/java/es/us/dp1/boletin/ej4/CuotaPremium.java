package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteComponent
public class CuotaPremium implements Cuota {
    @Override public double precio() { return 50.0; }
    @Override public String descripcion() { return "Cuota premium"; }
}
