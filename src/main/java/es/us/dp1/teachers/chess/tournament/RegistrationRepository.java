package es.us.dp1.teachers.chess.tournament;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface RegistrationRepository extends CrudRepository<Registration, Integer> {

    List<Registration> findByTournamentId(Integer tournamentId);
}
