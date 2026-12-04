package es.us.dp1.teachers.chess.shop.lifecycle;

import org.jpatterns.gof.StatePattern;

@StatePattern.State
public interface OrderState {

    void pay(OrderProcess order);

    void ship(OrderProcess order);

    void deliver(OrderProcess order);

    void cancel(OrderProcess order);

    String getName();
}
