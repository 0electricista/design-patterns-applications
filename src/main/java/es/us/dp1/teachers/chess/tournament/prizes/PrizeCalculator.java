package es.us.dp1.teachers.chess.tournament.prizes;

import java.util.List;

import org.jpatterns.gof.StrategyPattern;

@StrategyPattern.Context
public class PrizeCalculator {

    private PrizeDistribution distribution;

    public PrizeCalculator(PrizeDistribution distribution) {
        this.distribution = distribution;
    }

    public void setDistribution(PrizeDistribution distribution) {
        this.distribution = distribution;
    }

    public List<Double> calculatePrizes(double pot) {
        return distribution.distribute(pot);
    }
}
