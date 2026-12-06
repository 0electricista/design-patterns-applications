package es.us.dp1.boletin.ej2;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;

@CommandPattern.ConcreteCommand
@CompositePattern.Leaf
public class InsertarTexto implements Comando {

    private final Documento documento;
    private final int posicion;
    private final String texto;

    public InsertarTexto(Documento documento, int posicion, String texto) {
        this.documento = documento;
        this.posicion = posicion;
        this.texto = texto;
    }

    @Override
    public void ejecutar() {
        documento.insertar(posicion, texto);
    }

    @Override
    public void deshacer() {
        documento.borrar(posicion, texto.length());
    }
}
