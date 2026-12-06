package es.us.dp1.patrones.builder;

import java.time.LocalDateTime;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.User;

/** Guarda los datos comunes a todos los builders (interfaz fluida: cada with devuelve this). */
public abstract class AbstractChessMatchBuilder implements ChessMatchBuilder {

    protected String name;
    protected User creator;
    protected User opponent;
    protected LocalDateTime start;

    @Override
    public ChessMatchBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public ChessMatchBuilder withCreator(User creator) {
        this.creator = creator;
        return this;
    }

    @Override
    public ChessMatchBuilder withOpponent(User opponent) {
        this.opponent = opponent;
        return this;
    }

    @Override
    public ChessMatchBuilder withStart(LocalDateTime start) {
        this.start = start;
        return this;
    }

    @Override
    public abstract ChessMatch build();
}
