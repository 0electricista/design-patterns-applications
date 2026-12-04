package es.us.dp1.teachers.chess.shop.lifecycle;

import org.jpatterns.gof.StatePattern;

@StatePattern.ConcreteState
public class PaidState implements OrderState {

    @Override
    public void pay(OrderProcess order) {
        throw new IllegalStateException("No se puede pagar un pedido en estado " + getName());
    }

    @Override
    public void ship(OrderProcess order) {
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(OrderProcess order) {
        throw new IllegalStateException("No se puede entregar un pedido en estado " + getName());
    }

    @Override
    public void cancel(OrderProcess order) {
        order.setState(new CancelledState());
    }

    @Override
    public String getName() {
        return "PAID";
    }
}
