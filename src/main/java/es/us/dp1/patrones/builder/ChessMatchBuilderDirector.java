package es.us.dp1.patrones.builder;

import java.util.Set;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.ChessMatchType;

@BuilderPattern.Director(participants = { ChessMatch.class, StandardChessMatchBuilder.class,
        SpeedyChessMatchBuilder.class })
public class ChessMatchBuilderDirector {

    /**
     * Devuelve un builder NUEVO cada vez. (En la live coding se guardaban dos
     * instancias en un Map: funciona, pero los datos de una partida se quedan
     * "pegados" en el builder para la siguiente.)
     */
    public ChessMatchBuilder ofType(ChessMatchType type) {
        if (type == null)
            throw new IllegalArgumentException("Unsupported match type: null");
        return switch (type) {
            case STANDARD -> new StandardChessMatchBuilder();
            case SPEEDY -> new SpeedyChessMatchBuilder();
        };
    }

    public Set<ChessMatchType> getSupportedMatchTypes() {
        return Set.of(ChessMatchType.values());
    }
}
