package es.us.dp1.boletin.ej2;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;

@CompositePattern.Composite
@CommandPattern.ConcreteCommand
public class Macro implements Comando {

    private final String nombre;
    private final List<Comando> comandos = new ArrayList<>();

    public Macro(String nombre) {
        this.nombre = nombre;
    }

    public Macro anadir(Comando comando) {
        comandos.add(comando);
        return this;
    }

    @Override
    public void ejecutar() {
        comandos.forEach(Comando::ejecutar);
    }

    @Override
    public void deshacer() {
        for (int i = comandos.size() - 1; i >= 0; i--)
            comandos.get(i).deshacer();
    }

    public String getNombre() { return nombre; }
    public List<Comando> getComandos() { return List.copyOf(comandos); }
}
