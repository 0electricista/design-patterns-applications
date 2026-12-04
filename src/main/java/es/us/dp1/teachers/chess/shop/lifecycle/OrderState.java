package es.us.dp1.teachers.chess.shop.lifecycle;

public interface OrderState {

    void pay(OrderProcess order);

    void ship(OrderProcess order);

    void deliver(OrderProcess order);

    void cancel(OrderProcess order);

    String getName();
}
