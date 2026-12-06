package es.us.dp1.patrones.builder;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.ChessMatchType;

@BuilderPattern.ConcreteBuilder(participants = { ChessMatch.class })
public class SpeedyChessMatchBuilder extends StandardChessMatchBuilder {

    @Override
    public ChessMatch build() {
        ChessMatch match = super.build();
        match.setType(ChessMatchType.SPEEDY);
        match.setTurnDuration(120L);
        return match;
    }
}
