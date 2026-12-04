package es.us.dp1.teachers.chess.academy.plans;

import lombok.Getter;
import lombok.Setter;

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
        // TODO Ejercicio 2
        return 0;
    }
}
