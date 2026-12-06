package es.us.dp1.boletin.ej4;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.Component
public interface Cuota {
    double precio();
    String descripcion();
}
