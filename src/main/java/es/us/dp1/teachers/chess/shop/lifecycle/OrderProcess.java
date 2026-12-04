package es.us.dp1.teachers.chess.shop.lifecycle;

import org.jpatterns.gof.StatePattern;

@StatePattern.Context
public class OrderProcess {

    private OrderState state;

    /** Un pedido nuevo empieza siempre en el estado CART. */
    public OrderProcess() {
        this.state = new CartState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public OrderState getState() {
        return state;
    }

    public String getStatusName() {
        return state.getName();
    }

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
