package es.us.dp1.teachers.chess.tournament.prizes;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteComponent
public class BasePrize implements Prize {

    private final double amount;

    public BasePrize(double amount) {
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public String getDescription() {
        return "Premio base";
    }
}
