package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteComponent
public class CuotaBasica implements Cuota {
    @Override public double precio() { return 30.0; }
    @Override public String descripcion() { return "Cuota básica"; }
}
