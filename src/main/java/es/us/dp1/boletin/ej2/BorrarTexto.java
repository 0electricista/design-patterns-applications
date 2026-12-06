package es.us.dp1.boletin.ej2;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;

@CommandPattern.ConcreteCommand
@CompositePattern.Leaf
public class BorrarTexto implements Comando {

    private final Documento documento;
    private final int posicion;
    private final int longitud;
    private String borrado; // se rellena al ejecutar: es lo que hay que restaurar

    public BorrarTexto(Documento documento, int posicion, int longitud) {
        this.documento = documento;
        this.posicion = posicion;
        this.longitud = longitud;
    }

    @Override
    public void ejecutar() {
        borrado = documento.borrar(posicion, longitud);
    }

    @Override
    public void deshacer() {
        documento.insertar(posicion, borrado);
    }
}
