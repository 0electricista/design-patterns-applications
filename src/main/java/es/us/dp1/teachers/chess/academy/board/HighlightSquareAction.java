package es.us.dp1.teachers.chess.academy.board;

import org.jpatterns.gof.CommandPattern;

@CommandPattern.ConcreteCommand
public class HighlightSquareAction implements BoardAction {

    private final AnalysisBoard board;
    private final String square;
    private boolean changed = false;

    public HighlightSquareAction(AnalysisBoard board, String square) {
        this.board = board;
        this.square = square;
    }

    @Override
    public void execute() {
        changed = board.highlight(square);
    }

    @Override
    public void undo() {
        // Solo deshacemos si esta acción resaltó realmente la casilla
        if (changed)
            board.unhighlight(square);
    }
}
