package es.us.dp1.boletin.ej5;

import org.jpatterns.gof.FlyweightPattern;

/** Estado intrínseco, compartido por miles de butacas: inmutable. */
@FlyweightPattern.Flyweight
public final class TipoButaca {

    private final CategoriaButaca categoria;
    private final double precio;

    TipoButaca(CategoriaButaca categoria) { // solo la fábrica lo crea
        this.categoria = categoria;
        this.precio = categoria.getPrecioBase();
    }

    public CategoriaButaca getCategoria() { return categoria; }
    public double getPrecio() { return precio; }

    /** Operación que recibe el estado extrínseco (fila y número) como parámetros. */
    public String etiqueta(int fila, int numero) {
        return categoria + " F" + fila + "-" + numero;
    }
}
