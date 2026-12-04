package es.us.dp1.teachers.chess.tournament;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TournamentService {

    private final TournamentRepository tournamentRepository;
    private final RegistrationRepository registrationRepository;

    @Autowired
    public TournamentService(TournamentRepository tournamentRepository,
            RegistrationRepository registrationRepository) {
        this.tournamentRepository = tournamentRepository;
        this.registrationRepository = registrationRepository;
    }

    @Transactional(readOnly = true)
    public List<Tournament> findAll() {
        return tournamentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Tournament> findById(Integer id) {
        return tournamentRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Registration> findRegistrationsByTournament(Integer tournamentId) {
        return registrationRepository.findByTournamentId(tournamentId);
    }

    // Ejercicio 1: añada aquí el método getTournamentsWithAverageEloAbove
}
