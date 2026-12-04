package es.us.dp1.teachers.chess.academy.board;

import org.jpatterns.gof.CommandPattern;

@CommandPattern.Command
public interface BoardAction {

    void execute();

    void undo();
}
