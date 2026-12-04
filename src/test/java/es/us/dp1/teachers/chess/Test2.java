package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.annotation.Annotation;
import java.util.List;

import org.jpatterns.gof.DecoratorPattern;
import org.jpatterns.gof.StrategyPattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.tournament.prizes.BasePrize;
import es.us.dp1.teachers.chess.tournament.prizes.EqualSplitDistribution;
import es.us.dp1.teachers.chess.tournament.prizes.PodiumDistribution;
import es.us.dp1.teachers.chess.tournament.prizes.Prize;
import es.us.dp1.teachers.chess.tournament.prizes.PrizeBonus;
import es.us.dp1.teachers.chess.tournament.prizes.PrizeCalculator;
import es.us.dp1.teachers.chess.tournament.prizes.PrizeDistribution;
import es.us.dp1.teachers.chess.tournament.prizes.SponsorBonus;
import es.us.dp1.teachers.chess.tournament.prizes.WinnerTakesAllDistribution;
import es.us.dp1.teachers.chess.tournament.prizes.YouthBonus;

public class Test2 {

    private static final double DELTA = 0.001;

    private void assertAnnotated(Class<?> type, Class<? extends Annotation> annotation) {
        assertNotNull(type.getAnnotation(annotation), "La clase/interfaz " + type.getSimpleName()
                + " debería estar anotada con @" + annotation.getEnclosingClass().getSimpleName() + "."
                + annotation.getSimpleName());
    }

    private void assertPrizes(List<Double> expected, List<Double> actual) {
        assertEquals(expected.size(), actual.size(), "Número de premios incorrecto: " + actual);
        for (int i = 0; i < expected.size(); i++)
            assertEquals(expected.get(i), actual.get(i), DELTA, "Premio del puesto " + (i + 1));
    }

    // ---------------- Requisito A: reparto de la bolsa ----------------

    @Test
    void test2DistributionAnnotations() {
        assertAnnotated(PrizeDistribution.class, StrategyPattern.Strategy.class);
        assertAnnotated(WinnerTakesAllDistribution.class, StrategyPattern.ConcreteStrategy.class);
        assertAnnotated(PodiumDistribution.class, StrategyPattern.ConcreteStrategy.class);
        assertAnnotated(EqualSplitDistribution.class, StrategyPattern.ConcreteStrategy.class);
        assertAnnotated(PrizeCalculator.class, StrategyPattern.Context.class);
    }

    @Test
    void test2Distributions() {
        assertPrizes(List.of(1000.0), new WinnerTakesAllDistribution().distribute(1000));
        assertPrizes(List.of(500.0, 300.0, 200.0), new PodiumDistribution().distribute(1000));
        assertPrizes(List.of(250.0, 250.0, 250.0, 250.0), new EqualSplitDistribution(4).distribute(1000));
        assertPrizes(List.of(300.0, 300.0), new EqualSplitDistribution(2).distribute(600));
    }

    @Test
    void test2CalculatorDelegatesAndCanChangeDistribution() {
        PrizeCalculator calculator = new PrizeCalculator(new WinnerTakesAllDistribution());
        assertPrizes(List.of(800.0), calculator.calculatePrizes(800));
        calculator.setDistribution(new PodiumDistribution());
        assertPrizes(List.of(400.0, 240.0, 160.0), calculator.calculatePrizes(800));
        calculator.setDistribution(new EqualSplitDistribution(5));
        assertPrizes(List.of(160.0, 160.0, 160.0, 160.0, 160.0), calculator.calculatePrizes(800));
    }

    // ---------------- Requisito B: bonificaciones acumulables ----------------

    @Test
    void test2BonusAnnotations() {
        assertAnnotated(Prize.class, DecoratorPattern.Component.class);
        assertAnnotated(BasePrize.class, DecoratorPattern.ConcreteComponent.class);
        assertAnnotated(PrizeBonus.class, DecoratorPattern.Decorator.class);
        assertAnnotated(SponsorBonus.class, DecoratorPattern.ConcreteDecorator.class);
        assertAnnotated(YouthBonus.class, DecoratorPattern.ConcreteDecorator.class);
    }

    @Test
    void test2BasePrize() {
        Prize p = new BasePrize(100);
        assertEquals(100.0, p.getAmount(), DELTA);
        assertEquals("Premio base", p.getDescription());
    }

    @Test
    void test2SingleBonuses() {
        Prize sponsor = new SponsorBonus(new BasePrize(200));
        assertEquals(220.0, sponsor.getAmount(), DELTA);
        assertEquals("Premio base + patrocinador", sponsor.getDescription());
        Prize youth = new YouthBonus(new BasePrize(200));
        assertEquals(250.0, youth.getAmount(), DELTA);
        assertEquals("Premio base + juventud", youth.getDescription());
    }

    @Test
    void test2BonusesCanBeStackedInAnyOrder() {
        Prize p1 = new YouthBonus(new SponsorBonus(new BasePrize(100)));
        assertEquals(160.0, p1.getAmount(), DELTA);
        assertEquals("Premio base + patrocinador + juventud", p1.getDescription());
        Prize p2 = new SponsorBonus(new YouthBonus(new BasePrize(100)));
        assertEquals(165.0, p2.getAmount(), DELTA);
        Prize p3 = new SponsorBonus(new SponsorBonus(new BasePrize(100)));
        assertEquals(121.0, p3.getAmount(), DELTA);
        assertTrue(p3 instanceof PrizeBonus);
    }
}
