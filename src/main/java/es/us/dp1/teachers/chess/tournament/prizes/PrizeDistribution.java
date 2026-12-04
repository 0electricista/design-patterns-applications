package es.us.dp1.teachers.chess.tournament.prizes;

import java.util.List;

import org.jpatterns.gof.StrategyPattern;

@StrategyPattern.Strategy
public interface PrizeDistribution {

    /**
     * Reparte la bolsa de premios. La posición i de la lista es el premio del
     * jugador clasificado en el puesto i+1.
     */
    List<Double> distribute(double pot);
}
