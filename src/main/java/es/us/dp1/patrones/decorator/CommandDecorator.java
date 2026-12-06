package es.us.dp1.patrones.decorator;

import org.jpatterns.gof.DecoratorPattern;

import es.us.dp1.patrones.command.Command;

/** Es un Command y además TIENE un Command: por defecto delega todo en él. */
@DecoratorPattern.Decorator
public abstract class CommandDecorator implements Command {

    private final Command wrapped;

    protected CommandDecorator(Command wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void execute() {
        wrapped.execute();
    }

    @Override
    public void undo() {
        wrapped.undo();
    }

    public Command getWrapped() {
        return wrapped;
    }

    @Override
    public String toString() {
        return wrapped.toString();
    }
}
