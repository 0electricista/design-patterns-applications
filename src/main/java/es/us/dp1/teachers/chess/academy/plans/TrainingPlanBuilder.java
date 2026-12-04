package es.us.dp1.teachers.chess.academy.plans;

import org.jpatterns.gof.BuilderPattern;

@BuilderPattern.Builder
public interface TrainingPlanBuilder {

    void reset(String name);

    void setDuration(int weeks, int sessionsPerWeek);

    void addTactics();

    void addEndgames();

    void addOpenings();

    void addFinalTournament();

    TrainingPlan getResult();
}
