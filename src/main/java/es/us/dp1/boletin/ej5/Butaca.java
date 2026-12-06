package es.us.dp1.boletin.ej5;

import java.util.Optional;

import org.jpatterns.gof.CompositePattern;

/** Hoja del Composite. Guarda el estado EXTRÍNSECO y una referencia al flyweight. */
@CompositePattern.Leaf
public class Butaca implements ElementoSala {

    private final int fila;
    private final int numero;
    private final TipoButaca tipo;
    private boolean ocupada;

    public Butaca(int fila, int numero, TipoButaca tipo) {
        this.fila = fila;
        this.numero = numero;
        this.tipo = tipo;
    }

    public void ocupar() {
        if (ocupada)
            throw new IllegalStateException("La butaca " + getEtiqueta() + " ya está ocupada");
        ocupada = true;
    }

    @Override public int capacidad() { return 1; }
    @Override public int butacasLibres() { return ocupada ? 0 : 1; }
    @Override public double recaudacion() { return ocupada ? tipo.getPrecio() : 0.0; }

    @Override
    public Optional<Butaca> buscarLibre(CategoriaButaca categoria) {
        return !ocupada && tipo.getCategoria() == categoria ? Optional.of(this) : Optional.empty();
    }

    public String getEtiqueta() { return tipo.etiqueta(fila, numero); }
    public TipoButaca getTipo() { return tipo; }
    public boolean isOcupada() { return ocupada; }
}
