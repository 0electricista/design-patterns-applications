package es.us.dp1.boletin.ej5;

import java.util.Optional;

// TODO anotación jpatterns
public interface ElementoSala {
    int capacidad();
    int butacasLibres();
    double recaudacion();
    Optional<Butaca> buscarLibre(CategoriaButaca categoria);
}
