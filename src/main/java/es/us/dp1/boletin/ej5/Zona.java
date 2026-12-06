package es.us.dp1.boletin.ej5;

import java.util.Optional;

// TODO anotación jpatterns
public class Zona implements ElementoSala {

    public Zona(String nombre) {
    }

    public Zona anadir(ElementoSala elemento) { throw new UnsupportedOperationException("TODO"); }

    @Override public int capacidad() { throw new UnsupportedOperationException("TODO"); }
    @Override public int butacasLibres() { throw new UnsupportedOperationException("TODO"); }
    @Override public double recaudacion() { throw new UnsupportedOperationException("TODO"); }
    @Override public Optional<Butaca> buscarLibre(CategoriaButaca categoria) { throw new UnsupportedOperationException("TODO"); }
}
