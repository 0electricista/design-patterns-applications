package es.us.dp1.teachers.chess.shop.lifecycle;

import org.jpatterns.gof.StatePattern;

@StatePattern.ConcreteState
public class DeliveredState implements OrderState {

    @Override
    public void pay(OrderProcess order) {
        throw new IllegalStateException("No se puede pagar un pedido en estado " + getName());
    }

    @Override
    public void ship(OrderProcess order) {
        throw new IllegalStateException("No se puede enviar un pedido en estado " + getName());
    }

    @Override
    public void deliver(OrderProcess order) {
        throw new IllegalStateException("No se puede entregar un pedido en estado " + getName());
    }

    @Override
    public void cancel(OrderProcess order) {
        throw new IllegalStateException("No se puede cancelar un pedido en estado " + getName());
    }

    @Override
    public String getName() {
        return "DELIVERED";
    }
}
