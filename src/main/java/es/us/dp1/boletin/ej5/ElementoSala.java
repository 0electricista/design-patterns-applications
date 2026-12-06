package es.us.dp1.boletin.ej5;

import java.util.Optional;

import org.jpatterns.gof.CompositePattern;

@CompositePattern.Component
public interface ElementoSala {
    int capacidad();
    int butacasLibres();
    double recaudacion();
    Optional<Butaca> buscarLibre(CategoriaButaca categoria);
}
