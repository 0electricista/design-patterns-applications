package es.us.dp1.boletin.ej2;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;

@CommandPattern.Command
@CompositePattern.Component
public interface Comando {
    void ejecutar();
    void deshacer();
}
