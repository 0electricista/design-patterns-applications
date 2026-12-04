package es.us.dp1.teachers.chess.academy.plans;

import org.jpatterns.gof.BuilderPattern;

@BuilderPattern.ConcreteBuilder(participants = { TrainingPlan.class })
public class InPersonTrainingPlanBuilder implements TrainingPlanBuilder {

    private static final double PRICE_PER_SESSION = 25;

    private TrainingPlan plan = new TrainingPlan();

    @Override
    public void reset(String name) {
        plan = new TrainingPlan();
        plan.setName(name);
        plan.setPricePerSession(PRICE_PER_SESSION);
    }

    @Override
    public void setDuration(int weeks, int sessionsPerWeek) {
        plan.setWeeks(weeks);
        plan.setSessionsPerWeek(sessionsPerWeek);
    }

    @Override
    public void addTactics() {
        plan.setTactics(true);
    }

    @Override
    public void addEndgames() {
        plan.setEndgames(true);
    }

    @Override
    public void addOpenings() {
        plan.setOpenings(true);
    }

    @Override
    public void addFinalTournament() {
        plan.setFinalTournament(true);
    }

    @Override
    public TrainingPlan getResult() {
        return plan;
    }
}
