package es.us.dp1.patrones.builder;

import java.util.Set;

import es.us.dp1.patrones.ajedrez.ChessMatchType;

// TODO anotación jpatterns (con participants)
public class ChessMatchBuilderDirector {

    /**
     * TODO BUILDER: devuelve el builder adecuado para el tipo (un builder NUEVO cada vez).
     * Si type es null -> IllegalArgumentException.
     */
    public ChessMatchBuilder ofType(ChessMatchType type) {
        throw new UnsupportedOperationException("TODO Builder: ofType");
    }

    public Set<ChessMatchType> getSupportedMatchTypes() {
        return Set.of(ChessMatchType.values());
    }
}
