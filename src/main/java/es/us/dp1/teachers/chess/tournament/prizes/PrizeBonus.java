package es.us.dp1.teachers.chess.tournament.prizes;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.Decorator
public abstract class PrizeBonus implements Prize {

    protected final Prize prize;

    protected PrizeBonus(Prize prize) {
        this.prize = prize;
    }
}
