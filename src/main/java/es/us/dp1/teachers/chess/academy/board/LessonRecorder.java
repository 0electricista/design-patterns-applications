package es.us.dp1.teachers.chess.academy.board;

import java.util.ArrayDeque;
import java.util.Deque;

import org.jpatterns.gof.CommandPattern;

@CommandPattern.Invoker
public class LessonRecorder {

    private final Deque<BoardAction> history = new ArrayDeque<>();

    public void run(BoardAction action) {
        action.execute();
        history.push(action);
    }

    public void undoLast() {
        if (!history.isEmpty())
            history.pop().undo();
    }

    public int getHistorySize() {
        return history.size();
    }
}
