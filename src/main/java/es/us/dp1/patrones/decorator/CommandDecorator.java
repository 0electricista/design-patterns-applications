package es.us.dp1.patrones.decorator;

import es.us.dp1.patrones.command.Command;

/**
 * TODO DECORATOR: un decorador ES un Command y además TIENE (envuelve) un Command.
 * Por defecto delega execute, undo y toString en el comando envuelto.
 */
// TODO anotación jpatterns
public abstract class CommandDecorator implements Command {

    protected CommandDecorator(Command wrapped) {
    }

    @Override
    public void execute() {
        throw new UnsupportedOperationException("TODO Decorator");
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("TODO Decorator");
    }

    public Command getWrapped() {
        throw new UnsupportedOperationException("TODO Decorator");
    }
}
