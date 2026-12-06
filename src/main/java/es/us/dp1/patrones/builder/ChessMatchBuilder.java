package es.us.dp1.patrones.builder;

import java.time.LocalDateTime;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.User;

// TODO anotación jpatterns: ¿qué rol del patrón Builder es esta interfaz?
public interface ChessMatchBuilder {
    ChessMatchBuilder withName(String name);
    ChessMatchBuilder withCreator(User creator);
    ChessMatchBuilder withOpponent(User opponent);
    ChessMatchBuilder withStart(LocalDateTime start);
    ChessMatch build();
}
