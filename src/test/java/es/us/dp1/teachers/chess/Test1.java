package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.teachers.chess.tournament.RegistrationRepository;
import es.us.dp1.teachers.chess.tournament.Tournament;
import es.us.dp1.teachers.chess.tournament.TournamentRepository;
import es.us.dp1.teachers.chess.tournament.TournamentService;

@DataJpaTest
public class Test1 {

    @Autowired
    TournamentRepository tournamentRepository;

    @Autowired
    RegistrationRepository registrationRepository;

    private List<String> names(List<Tournament> tournaments) {
        return tournaments.stream().map(Tournament::getName).toList();
    }

    @Test
    void test1FiltersByAverageElo() {
        List<Tournament> result = tournamentRepository
                .findTournamentsWithAverageEloAbove(LocalDate.of(2026, 1, 1), 1800.0);
        assertEquals(List.of("Gran Prix Andalucia", "Memorial Capablanca"), names(result),
                "Solo los torneos con ELO medio > 1800, ordenados por ELO medio descendente");
    }

    @Test
    void test1OrdersByAverageEloDescending() {
        List<Tournament> result = tournamentRepository
                .findTournamentsWithAverageEloAbove(LocalDate.of(2026, 1, 1), 1700.0);
        assertEquals(
                List.of("Gran Prix Andalucia", "Memorial Capablanca", "Sevilla Open 2026", "Copa Navidad Express"),
                names(result));
    }

    @Test
    void test1FiltersByStartDateInclusive() {
        List<Tournament> result = tournamentRepository
                .findTournamentsWithAverageEloAbove(LocalDate.of(2026, 9, 20), 1700.0);
        assertEquals(List.of("Gran Prix Andalucia", "Memorial Capablanca", "Copa Navidad Express"), names(result),
                "La fecha 'from' es inclusiva");
    }

    @Test
    void test1NoResults() {
        assertTrue(tournamentRepository.findTournamentsWithAverageEloAbove(LocalDate.of(2026, 1, 1), 3000.0)
                .isEmpty());
        assertTrue(tournamentRepository.findTournamentsWithAverageEloAbove(LocalDate.of(2030, 1, 1), 0.0)
                .isEmpty());
    }

    @Test
    void test1TournamentsWithoutRegistrationsAreNotReturned() {
        List<Tournament> result = tournamentRepository
                .findTournamentsWithAverageEloAbove(LocalDate.of(2026, 1, 1), 0.0);
        assertEquals(5, result.size(), "El torneo sin inscripciones no tiene ELO medio y no debe aparecer");
    }

    @Test
    void test1ServiceDelegatesToRepository() throws Exception {
        TournamentService service = new TournamentService(tournamentRepository, registrationRepository);
        Method m = Arrays.stream(service.getClass().getMethods())
                .filter(x -> x.getName().equals("getTournamentsWithAverageEloAbove"))
                .findFirst().orElse(null);
        assertNotNull(m, "Debe existir el método getTournamentsWithAverageEloAbove en TournamentService");
        LocalDate from = LocalDate.of(2026, 1, 1);
        Object result = m.invoke(service, from, 1700.0);
        assertEquals(tournamentRepository.findTournamentsWithAverageEloAbove(from, 1700.0), result);
    }
}
