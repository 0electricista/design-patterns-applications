package es.us.dp1.teachers.chess.tournament.prizes;

import java.util.List;

import org.jpatterns.gof.StrategyPattern;

@StrategyPattern.ConcreteStrategy
public class WinnerTakesAllDistribution implements PrizeDistribution {

    @Override
    public List<Double> distribute(double pot) {
        return List.of(pot);
    }
}
