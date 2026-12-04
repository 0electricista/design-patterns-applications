package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;

import org.jpatterns.gof.BuilderPattern;
import org.jpatterns.gof.CommandPattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.academy.board.AddAnnotationAction;
import es.us.dp1.teachers.chess.academy.board.AnalysisBoard;
import es.us.dp1.teachers.chess.academy.board.BoardAction;
import es.us.dp1.teachers.chess.academy.board.HighlightSquareAction;
import es.us.dp1.teachers.chess.academy.board.LessonRecorder;
import es.us.dp1.teachers.chess.academy.plans.InPersonTrainingPlanBuilder;
import es.us.dp1.teachers.chess.academy.plans.OnlineTrainingPlanBuilder;
import es.us.dp1.teachers.chess.academy.plans.TrainingPlan;
import es.us.dp1.teachers.chess.academy.plans.TrainingPlanBuilder;
import es.us.dp1.teachers.chess.academy.plans.TrainingPlanDirector;

public class Test2 {

    private static final double DELTA = 0.001;

    private void assertAnnotated(Class<?> type, Class<? extends Annotation> annotation) {
        assertNotNull(type.getAnnotation(annotation), "La clase/interfaz " + type.getSimpleName()
                + " debería estar anotada con @" + annotation.getEnclosingClass().getSimpleName() + "."
                + annotation.getSimpleName());
    }

    // ---------------- Requisito A: planes de entrenamiento ----------------

    @Test
    void test2PlanAnnotations() {
        assertAnnotated(TrainingPlan.class, BuilderPattern.Product.class);
        assertAnnotated(TrainingPlanBuilder.class, BuilderPattern.Builder.class);
        assertAnnotated(OnlineTrainingPlanBuilder.class, BuilderPattern.ConcreteBuilder.class);
        assertAnnotated(InPersonTrainingPlanBuilder.class, BuilderPattern.ConcreteBuilder.class);
        assertAnnotated(TrainingPlanDirector.class, BuilderPattern.Director.class);
    }

    @Test
    void test2IntensivePlan() {
        TrainingPlanDirector director = new TrainingPlanDirector();
        TrainingPlanBuilder online = new OnlineTrainingPlanBuilder();
        director.makeIntensivePlan(online);
        TrainingPlan plan = online.getResult();
        assertEquals("Intensivo", plan.getName());
        assertEquals(4, plan.getWeeks());
        assertEquals(5, plan.getSessionsPerWeek());
        assertTrue(plan.isTactics() && plan.isEndgames() && plan.isOpenings() && plan.isFinalTournament());
        assertEquals(250.0, plan.getTotalPrice(), DELTA);

        TrainingPlanBuilder inPerson = new InPersonTrainingPlanBuilder();
        director.makeIntensivePlan(inPerson);
        assertEquals(550.0, inPerson.getResult().getTotalPrice(), DELTA);
    }

    @Test
    void test2WeekendPlan() {
        TrainingPlanDirector director = new TrainingPlanDirector();
        TrainingPlanBuilder inPerson = new InPersonTrainingPlanBuilder();
        director.makeWeekendPlan(inPerson);
        TrainingPlan plan = inPerson.getResult();
        assertEquals("Fin de semana", plan.getName());
        assertEquals(8, plan.getWeeks());
        assertEquals(2, plan.getSessionsPerWeek());
        assertTrue(plan.isTactics());
        assertFalse(plan.isEndgames() || plan.isOpenings() || plan.isFinalTournament());
        assertEquals(400.0, plan.getTotalPrice(), DELTA);
    }

    @Test
    void test2ResetStartsANewPlan() {
        TrainingPlanDirector director = new TrainingPlanDirector();
        TrainingPlanBuilder online = new OnlineTrainingPlanBuilder();
        director.makeIntensivePlan(online);
        TrainingPlan first = online.getResult();
        director.makeWeekendPlan(online);
        TrainingPlan second = online.getResult();
        assertNotSame(first, second, "Cada reset debe crear un plan nuevo");
        assertFalse(second.isFinalTournament(), "El plan nuevo no debe arrastrar partes del anterior");
        assertEquals(160.0, second.getTotalPrice(), DELTA);
        assertEquals(250.0, first.getTotalPrice(), DELTA);
    }

    // ---------------- Requisito B: acciones sobre la pizarra con deshacer ----------------

    @Test
    void test2BoardAnnotations() {
        assertAnnotated(BoardAction.class, CommandPattern.Command.class);
        assertAnnotated(AddAnnotationAction.class, CommandPattern.ConcreteCommand.class);
        assertAnnotated(HighlightSquareAction.class, CommandPattern.ConcreteCommand.class);
        assertAnnotated(LessonRecorder.class, CommandPattern.Invoker.class);
        assertAnnotated(AnalysisBoard.class, CommandPattern.Receiver.class);
    }

    @Test
    void test2RunActions() {
        AnalysisBoard board = new AnalysisBoard();
        LessonRecorder recorder = new LessonRecorder();
        recorder.run(new AddAnnotationAction(board, "1. e4 e5"));
        recorder.run(new HighlightSquareAction(board, "f7"));
        recorder.run(new AddAnnotationAction(board, "2. Cf3"));
        assertEquals(List.of("1. e4 e5", "2. Cf3"), board.getAnnotations());
        assertEquals(Set.of("f7"), board.getHighlightedSquares());
        assertEquals(3, recorder.getHistorySize());
    }

    @Test
    void test2UndoInReverseOrder() {
        AnalysisBoard board = new AnalysisBoard();
        LessonRecorder recorder = new LessonRecorder();
        recorder.run(new AddAnnotationAction(board, "1. e4 e5"));
        recorder.run(new HighlightSquareAction(board, "f7"));
        recorder.run(new AddAnnotationAction(board, "2. Cf3"));
        recorder.undoLast();
        assertEquals(List.of("1. e4 e5"), board.getAnnotations());
        assertEquals(Set.of("f7"), board.getHighlightedSquares());
        recorder.undoLast();
        assertTrue(board.getHighlightedSquares().isEmpty());
        recorder.undoLast();
        assertTrue(board.getAnnotations().isEmpty());
        assertEquals(0, recorder.getHistorySize());
        recorder.undoLast(); // deshacer sin historial no debe fallar
    }

    @Test
    void test2UndoHighlightOfAlreadyHighlightedSquare() {
        AnalysisBoard board = new AnalysisBoard();
        LessonRecorder recorder = new LessonRecorder();
        recorder.run(new HighlightSquareAction(board, "d4"));
        recorder.run(new HighlightSquareAction(board, "d4"));
        recorder.undoLast();
        assertEquals(Set.of("d4"), board.getHighlightedSquares(),
                "Deshacer un resaltado que no cambió nada no debe quitar la casilla");
    }
}
