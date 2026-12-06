package es.us.dp1.patrones.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.jpatterns.gof.CompositePattern;

import es.us.dp1.patrones.command.Command;

@CompositePattern.Composite
public class CompositeCommand implements Command {

    private final String label;
    private final List<Command> children = new ArrayList<>();

    public CompositeCommand(String label, Command... commands) {
        this.label = label;
        this.children.addAll(List.of(commands));
    }

    public CompositeCommand add(Command command) {
        children.add(command);
        return this;
    }

    @Override
    public void execute() {
        children.forEach(Command::execute);
    }

    @Override
    public void undo() {
        // Los hijos se deshacen en orden INVERSO
        for (int i = children.size() - 1; i >= 0; i--)
            children.get(i).undo();
    }

    public List<Command> getChildren() {
        return List.copyOf(children);
    }

    @Override
    public String toString() {
        return label + ": " + children.stream().map(Command::toString).collect(Collectors.joining(" + "));
    }
}
