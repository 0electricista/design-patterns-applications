package es.us.dp1.teachers.chess.tournament;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface TournamentRepository extends CrudRepository<Tournament, Integer> {

    List<Tournament> findAll();

    @Query("""
            SELECT r.tournament FROM Registration r
            WHERE r.tournament.startDate >= ?1
            GROUP BY r.tournament
            HAVING AVG(r.eloAtRegistration) > ?2
            ORDER BY AVG(r.eloAtRegistration) DESC
            """)
    List<Tournament> findTournamentsWithAverageEloAbove(LocalDate from, Double minElo);
}
