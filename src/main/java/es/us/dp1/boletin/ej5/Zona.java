package es.us.dp1.boletin.ej5;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jpatterns.gof.CompositePattern;

/** Una sala, un patio, una fila...: cualquier agrupación de elementos. */
@CompositePattern.Composite
public class Zona implements ElementoSala {

    private final String nombre;
    private final List<ElementoSala> elementos = new ArrayList<>();

    public Zona(String nombre) {
        this.nombre = nombre;
    }

    public Zona anadir(ElementoSala elemento) {
        if (elemento == this)
            throw new IllegalArgumentException("Una zona no puede contenerse a sí misma");
        elementos.add(elemento);
        return this;
    }

    @Override
    public int capacidad() {
        return elementos.stream().mapToInt(ElementoSala::capacidad).sum();
    }

    @Override
    public int butacasLibres() {
        return elementos.stream().mapToInt(ElementoSala::butacasLibres).sum();
    }

    @Override
    public double recaudacion() {
        return elementos.stream().mapToDouble(ElementoSala::recaudacion).sum();
    }

    @Override
    public Optional<Butaca> buscarLibre(CategoriaButaca categoria) {
        for (ElementoSala e : elementos) {
            Optional<Butaca> libre = e.buscarLibre(categoria);
            if (libre.isPresent())
                return libre;
        }
        return Optional.empty();
    }

    public String getNombre() { return nombre; }
    public List<ElementoSala> getElementos() { return List.copyOf(elementos); }
}
