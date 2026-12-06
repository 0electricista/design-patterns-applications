package es.us.dp1.boletin.ej5;

import java.util.Optional;

// TODO anotación jpatterns
public class Butaca implements ElementoSala {

    public Butaca(int fila, int numero, TipoButaca tipo) {
    }

    public void ocupar() { throw new UnsupportedOperationException("TODO"); }

    @Override public int capacidad() { throw new UnsupportedOperationException("TODO"); }
    @Override public int butacasLibres() { throw new UnsupportedOperationException("TODO"); }
    @Override public double recaudacion() { throw new UnsupportedOperationException("TODO"); }
    @Override public Optional<Butaca> buscarLibre(CategoriaButaca categoria) { throw new UnsupportedOperationException("TODO"); }

    public String getEtiqueta() { throw new UnsupportedOperationException("TODO"); }
}
