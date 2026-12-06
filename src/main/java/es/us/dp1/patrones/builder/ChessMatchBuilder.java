package es.us.dp1.patrones.builder;

import java.time.LocalDateTime;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.User;

@BuilderPattern.Builder
public interface ChessMatchBuilder {
    ChessMatchBuilder withName(String name);
    ChessMatchBuilder withCreator(User creator);
    ChessMatchBuilder withOpponent(User opponent);
    ChessMatchBuilder withStart(LocalDateTime start);
    ChessMatch build();
}
