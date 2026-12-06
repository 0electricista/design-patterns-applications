package es.us.dp1.patrones.composite;

import java.util.List;

import es.us.dp1.patrones.command.Command;

/** TODO COMPOSITE: un comando formado por otros comandos (que a su vez pueden ser compuestos). */
// TODO anotación jpatterns
public class CompositeCommand implements Command {

    public CompositeCommand(String label, Command... commands) {
    }

    /** TODO: añade un hijo y devuelve this. */
    public CompositeCommand add(Command command) {
        throw new UnsupportedOperationException("TODO Composite");
    }

    /** TODO: ejecuta los hijos en orden. */
    @Override
    public void execute() {
        throw new UnsupportedOperationException("TODO Composite");
    }

    /** TODO: deshace los hijos en orden INVERSO. */
    @Override
    public void undo() {
        throw new UnsupportedOperationException("TODO Composite");
    }

    public List<Command> getChildren() {
        throw new UnsupportedOperationException("TODO Composite");
    }

    /** TODO: "label: hijo1 + hijo2 + ..." */
    @Override
    public String toString() {
        return super.toString();
    }
}
