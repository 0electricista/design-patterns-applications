package es.us.dp1.teachers.chess.tournament.prizes;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.ConcreteDecorator
public class SponsorBonus extends PrizeBonus {

    public SponsorBonus(Prize prize) {
        super(prize);
    }

    @Override
    public double getAmount() {
        return prize.getAmount() * 1.10;
    }

    @Override
    public String getDescription() {
        return prize.getDescription() + " + patrocinador";
    }
}
