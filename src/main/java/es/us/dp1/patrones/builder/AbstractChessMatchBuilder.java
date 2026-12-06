package es.us.dp1.patrones.builder;

import java.time.LocalDateTime;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.User;

/**
 * Guarda los datos comunes a todos los builders.
 * TODO: interfaz FLUIDA: cada withXxx guarda el dato y devuelve this.
 */
public abstract class AbstractChessMatchBuilder implements ChessMatchBuilder {

    protected String name;
    protected User creator;
    protected User opponent;
    protected LocalDateTime start;

    @Override
    public ChessMatchBuilder withName(String name) {
        throw new UnsupportedOperationException("TODO Builder: withName");
    }

    @Override
    public ChessMatchBuilder withCreator(User creator) {
        throw new UnsupportedOperationException("TODO Builder: withCreator");
    }

    @Override
    public ChessMatchBuilder withOpponent(User opponent) {
        throw new UnsupportedOperationException("TODO Builder: withOpponent");
    }

    @Override
    public ChessMatchBuilder withStart(LocalDateTime start) {
        throw new UnsupportedOperationException("TODO Builder: withStart");
    }

    @Override
    public abstract ChessMatch build();
}
