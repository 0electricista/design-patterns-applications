package es.us.dp1.patrones.flyweight;

import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;

// TODO anotación jpatterns
public class PieceFlyweightFactory {

    /**
     * TODO FLYWEIGHT: si ya existe el flyweight para (type, color) devuélvelo;
     * si no, créalo, guárdalo en un Map y devuélvelo. (Pista: computeIfAbsent)
     */
    public PieceFlyweight get(PieceType type, PieceColor color) {
        throw new UnsupportedOperationException("TODO Flyweight: get");
    }

    /** TODO: cuántos flyweights distintos se han creado. */
    public int poolSize() {
        throw new UnsupportedOperationException("TODO Flyweight: poolSize");
    }
}
