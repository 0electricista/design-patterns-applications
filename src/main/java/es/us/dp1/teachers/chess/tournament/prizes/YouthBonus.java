package es.us.dp1.teachers.chess.tournament.prizes;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteDecorator
public class YouthBonus extends PrizeBonus {

    public YouthBonus(Prize prize) {
        super(prize);
    }

    @Override
    public double getAmount() {
        return prize.getAmount() + 50;
    }

    @Override
    public String getDescription() {
        return prize.getDescription() + " + juventud";
    }
}
