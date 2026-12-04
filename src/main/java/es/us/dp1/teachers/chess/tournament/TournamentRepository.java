package es.us.dp1.teachers.chess.tournament;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface TournamentRepository extends CrudRepository<Tournament, Integer> {

    List<Tournament> findAll();

    // Ejercicio 1: modifique esta consulta
    @Query("SELECT t FROM Tournament t")
    List<Tournament> findTournamentsWithAverageEloAbove(LocalDate from, Double minElo);
}
