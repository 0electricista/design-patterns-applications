package es.us.dp1.patrones.command;

// TODO anotaciones jpatterns: esta interfaz tiene un rol en Command y (más adelante) otro en Composite
public interface Command {
    void execute();
    void undo();

    /** Texto que se mostraría en el historial de movimientos. */
    default String getDescription() {
        return toString();
    }
}
