package es.us.dp1.teachers.chess.academy.plans;

import org.jpatterns.gof.BuilderPattern;

@BuilderPattern.Director(participants = { OnlineTrainingPlanBuilder.class, InPersonTrainingPlanBuilder.class })
public class TrainingPlanDirector {

    public void makeIntensivePlan(TrainingPlanBuilder builder) {
        builder.reset("Intensivo");
        builder.setDuration(4, 5);
        builder.addTactics();
        builder.addEndgames();
        builder.addOpenings();
        builder.addFinalTournament();
    }

    public void makeWeekendPlan(TrainingPlanBuilder builder) {
        builder.reset("Fin de semana");
        builder.setDuration(8, 2);
        builder.addTactics();
    }
}
