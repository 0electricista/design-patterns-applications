package es.us.dp1.teachers.chess.tournament.prizes;

import java.util.Collections;
import java.util.List;

import org.jpatterns.gof.StrategyPattern;

@StrategyPattern.ConcreteStrategy
public class EqualSplitDistribution implements PrizeDistribution {

    private final int numWinners;

    public EqualSplitDistribution(int numWinners) {
        this.numWinners = numWinners;
    }

    @Override
    public List<Double> distribute(double pot) {
        return Collections.nCopies(numWinners, pot / numWinners);
    }
}
