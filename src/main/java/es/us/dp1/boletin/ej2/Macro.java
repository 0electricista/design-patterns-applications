package es.us.dp1.boletin.ej2;

import java.util.List;

// TODO anotaciones jpatterns
public class Macro implements Comando {

    public Macro(String nombre) {
    }

    public Macro anadir(Comando comando) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void ejecutar() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void deshacer() {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Comando> getComandos() {
        throw new UnsupportedOperationException("TODO");
    }
}
