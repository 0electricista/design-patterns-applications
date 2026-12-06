package es.us.dp1.boletin.ej2;

import java.util.ArrayDeque;
import java.util.Deque;

import org.jpatterns.gof.CommandPattern;

@CommandPattern.Invoker
public class Editor {

    private final Deque<Comando> deshechables = new ArrayDeque<>();
    private final Deque<Comando> rehechables = new ArrayDeque<>();

    public void ejecutar(Comando comando) {
        comando.ejecutar();
        deshechables.push(comando);
        rehechables.clear(); // una acción nueva invalida lo que se podía rehacer
    }

    public void deshacer() {
        if (deshechables.isEmpty())
            throw new IllegalStateException("Nada que deshacer");
        Comando comando = deshechables.pop();
        comando.deshacer();
        rehechables.push(comando);
    }

    public void rehacer() {
        if (rehechables.isEmpty())
            throw new IllegalStateException("Nada que rehacer");
        Comando comando = rehechables.pop();
        comando.ejecutar();
        deshechables.push(comando);
    }

    public int numeroDeshacer() { return deshechables.size(); }
    public int numeroRehacer() { return rehechables.size(); }
}
