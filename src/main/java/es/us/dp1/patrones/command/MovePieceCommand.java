package es.us.dp1.patrones.command;

import es.us.dp1.patrones.ajedrez.Piece;

// TODO anotaciones jpatterns (Command y, más adelante, Composite)
public class MovePieceCommand implements Command {

    /**
     * TODO COMMAND: guarda la pieza, su posición ACTUAL (from) y el destino (to).
     * Guarda también el nombre "COLOR Tipo" (p. ej. "WHITE Knight") para la descripción,
     * porque el tipo de la pieza podría cambiar después (promoción).
     */
    public MovePieceCommand(Piece piece, int toX, int toY) {
    }

    // TODO COMMAND: coloca la pieza en el destino
    @Override
    public void execute() {
        throw new UnsupportedOperationException("TODO Command: execute");
    }

    // TODO COMMAND: devuelve la pieza a su origen
    @Override
    public void undo() {
        throw new UnsupportedOperationException("TODO Command: undo");
    }

    // TODO COMMAND: "WHITE Knight from (2, 1) to (3, 3)"
    @Override
    public String toString() {
        return super.toString();
    }
}
