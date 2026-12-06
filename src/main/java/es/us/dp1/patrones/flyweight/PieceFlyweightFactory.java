package es.us.dp1.patrones.flyweight;

import java.util.HashMap;
import java.util.Map;

import org.jpatterns.gof.FlyweightPattern;

import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;

@FlyweightPattern.FlyweightFactory
public class PieceFlyweightFactory {

    private final Map<String, PieceFlyweight> pool = new HashMap<>();

    /** Si ya existe el flyweight para (tipo, color) lo reutiliza; si no, lo crea y lo guarda. */
    public PieceFlyweight get(PieceType type, PieceColor color) {
        return pool.computeIfAbsent(type + "-" + color, key -> new PieceFlyweight(type, color));
    }

    public int poolSize() {
        return pool.size();
    }
}
