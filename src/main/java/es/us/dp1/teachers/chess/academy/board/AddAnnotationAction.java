package es.us.dp1.teachers.chess.academy.board;

import org.jpatterns.gof.CommandPattern;

@CommandPattern.ConcreteCommand
public class AddAnnotationAction implements BoardAction {

    private final AnalysisBoard board;
    private final String text;

    public AddAnnotationAction(AnalysisBoard board, String text) {
        this.board = board;
        this.text = text;
    }

    @Override
    public void execute() {
        board.addAnnotation(text);
    }

    @Override
    public void undo() {
        board.removeLastAnnotation();
    }
}
