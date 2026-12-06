package es.us.dp1.patrones.command;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;

@CommandPattern.Command
@CompositePattern.Component
public interface Command {
    void execute();
    void undo();

    /** Texto que se mostraría en el historial de movimientos. */
    default String getDescription() {
        return toString();
    }
}
