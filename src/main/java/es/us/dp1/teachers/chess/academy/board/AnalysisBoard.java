package es.us.dp1.teachers.chess.academy.board;

import org.jpatterns.gof.CommandPattern;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@CommandPattern.Receiver
/** Pizarra de análisis que usa el entrenador durante una clase. Se proporciona ya implementada. */
public class AnalysisBoard {

    private final List<String> annotations = new ArrayList<>();
    private final Set<String> highlightedSquares = new LinkedHashSet<>();

    public void addAnnotation(String text) {
        annotations.add(text);
    }

    public void removeLastAnnotation() {
        if (!annotations.isEmpty())
            annotations.remove(annotations.size() - 1);
    }

    /** @return true si la casilla no estaba resaltada y se ha resaltado ahora */
    public boolean highlight(String square) {
        return highlightedSquares.add(square);
    }

    public void unhighlight(String square) {
        highlightedSquares.remove(square);
    }

    public List<String> getAnnotations() {
        return List.copyOf(annotations);
    }

    public Set<String> getHighlightedSquares() {
        return Set.copyOf(highlightedSquares);
    }
}
