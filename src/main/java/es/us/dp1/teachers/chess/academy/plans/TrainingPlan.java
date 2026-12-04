package es.us.dp1.teachers.chess.academy.plans;

import org.jpatterns.gof.BuilderPattern;

import lombok.Getter;
import lombok.Setter;

@BuilderPattern.Product
@Getter
@Setter
public class TrainingPlan {

    private String name;
    private int weeks;
    private int sessionsPerWeek;
    private double pricePerSession;
    private boolean tactics;
    private boolean endgames;
    private boolean openings;
    private boolean finalTournament;

    /** Precio total = semanas × sesiones/semana × precio por sesión (+50 € si incluye torneo final). */
    public double getTotalPrice() {
        return weeks * sessionsPerWeek * pricePerSession + (finalTournament ? 50 : 0);
    }
}
