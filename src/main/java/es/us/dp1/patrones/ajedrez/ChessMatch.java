package es.us.dp1.patrones.ajedrez;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import es.us.dp1.patrones.command.Command;
import es.us.dp1.patrones.state.ChessMatchState;

// TODO anotaciones: esta clase juega un papel en Builder, Prototype, State y Command.
//      Cuando hagas cada ejercicio, añade aquí la anotación jpatterns correspondiente.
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

    /**
     * TODO STATE (Context): la partida no decide nada, DELEGA en su estado actual.
     * Si no tiene estado, lanza IllegalStateException.
     */
    public void movePiece(User user, int fromX, int fromY, int toX, int toY) {
        throw new UnsupportedOperationException("TODO State: ChessMatch.movePiece()");
    }

    /**
     * TODO STATE: guarda el nuevo estado y dile al estado cuál es su partida
     * (newState.setMatch(this)). Ojo: newState puede ser null.
     */
    public void changeState(ChessMatchState newState) {
        throw new UnsupportedOperationException("TODO State: ChessMatch.changeState()");
    }

    // -------------------------------------------------------------- COMMAND

    /** TODO COMMAND (Invoker): ejecuta el comando y guárdalo en commandsHistory. */
    public void executeCommand(Command command) {
        throw new UnsupportedOperationException("TODO Command: ChessMatch.executeCommand()");
    }

    /**
     * TODO COMMAND (Invoker): saca el ÚLTIMO comando del historial y deshazlo.
     * Si el historial está vacío lanza IllegalMoveException.
     */
    public void undoLastCommand() {
        throw new UnsupportedOperationException("TODO Command: ChessMatch.undoLastCommand()");
    }

    public List<Command> getCommandsHistory() {
        return List.copyOf(commandsHistory);
    }

    // ------------------------------------------------------------ PROTOTYPE

    /**
     * TODO PROTOTYPE: copia de la partida (para una revancha): copia nombre, jugadores,
     * inicio, duración de turno y tipo, y CLONA el tablero (no lo compartas).
     * La copia empieza sin estado y sin historial.
     */
    @Override
    public ChessMatch clone() {
        throw new UnsupportedOperationException("TODO Prototype: ChessMatch.clone()");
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
