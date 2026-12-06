package es.us.dp1.patrones.ajedrez;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.BuilderPattern;
import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.PrototypePattern;
import org.jpatterns.gof.StatePattern;

import es.us.dp1.patrones.command.Command;
import es.us.dp1.patrones.state.ChessMatchState;

@BuilderPattern.Product
@PrototypePattern.ConcretePrototype
@StatePattern.Context
@CommandPattern.Invoker
public class ChessMatch implements Cloneable {

    private String name;
    private User creator;      // juega con blancas
    private User opponent;     // juega con negras
    private LocalDateTime start;
    private Long turnDuration; // segundos por turno
    private ChessMatchType type;
    private ChessBoard board;

    // STATE: el estado actual de la partida (de quién es el turno)
    private ChessMatchState state;

    // COMMAND: historial de comandos ejecutados (para poder deshacer)
    private final List<Command> commandsHistory = new ArrayList<>();

    // ---------------------------------------------------------------- STATE

    /** STATE (Context): delega en el estado actual. */
    public void movePiece(User user, int fromX, int fromY, int toX, int toY) {
        if (state == null)
            throw new IllegalStateException("The match has no state");
        state.movePiece(user, fromX, fromY, toX, toY);
    }

    /** STATE: cambia el estado y le dice al nuevo estado cuál es su partida. */
    public void changeState(ChessMatchState newState) {
        this.state = newState;
        if (newState != null)
            newState.setMatch(this);
    }

    // -------------------------------------------------------------- COMMAND

    /** COMMAND (Invoker): ejecuta el comando y lo guarda en el historial. */
    public void executeCommand(Command command) {
        command.execute();
        commandsHistory.add(command);
    }

    /** COMMAND (Invoker): deshace el último comando ejecutado. */
    public void undoLastCommand() {
        if (commandsHistory.isEmpty())
            throw new IllegalMoveException("There are no movements to undo");
        Command last = commandsHistory.remove(commandsHistory.size() - 1);
        last.undo();
    }

    public List<Command> getCommandsHistory() {
        return List.copyOf(commandsHistory);
    }

    // ------------------------------------------------------------ PROTOTYPE

    /**
     * PROTOTYPE: copia de la partida para "jugar una revancha" o explorar una
     * variante. Mismos datos, pero tablero clonado en profundidad, sin estado
     * ni historial.
     */
    @Override
    public ChessMatch clone() {
        ChessMatch copy = new ChessMatch();
        copy.setName(name);
        copy.setCreator(creator);
        copy.setOpponent(opponent);
        copy.setStart(start);
        copy.setTurnDuration(turnDuration);
        copy.setType(type);
        copy.setBoard(board == null ? null : board.clone());
        return copy;
    }

    // ------------------------------------------------------ getters/setters

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public User getCreator() { return creator; }
    public void setCreator(User creator) { this.creator = creator; }
    public User getOpponent() { return opponent; }
    public void setOpponent(User opponent) { this.opponent = opponent; }
    public LocalDateTime getStart() { return start; }
    public void setStart(LocalDateTime start) { this.start = start; }
    public Long getTurnDuration() { return turnDuration; }
    public void setTurnDuration(Long turnDuration) { this.turnDuration = turnDuration; }
    public ChessMatchType getType() { return type; }
    public void setType(ChessMatchType type) { this.type = type; }
    public ChessBoard getBoard() { return board; }
    public void setBoard(ChessBoard board) { this.board = board; }
    public ChessMatchState getState() { return state; }
}
