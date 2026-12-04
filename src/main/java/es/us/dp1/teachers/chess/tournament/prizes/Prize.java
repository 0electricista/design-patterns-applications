package es.us.dp1.teachers.chess.tournament.prizes;

import org.jpatterns.gof.DecoratorPattern;

@DecoratorPattern.Component
public interface Prize {

    double getAmount();

    String getDescription();
}
