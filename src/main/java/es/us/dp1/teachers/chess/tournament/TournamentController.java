package es.us.dp1.teachers.chess.tournament;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.teachers.chess.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/api/v1/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;

    @Autowired
    public TournamentController(TournamentService tournamentService) {
        this.tournamentService = tournamentService;
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<TournamentSummaryDTO> getSummary(@PathVariable Integer id) {
        Tournament t = tournamentService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament", "id", id));
        List<String> players = tournamentService.findRegistrationsByTournament(id).stream()
                .map(r -> r.getPlayer().getUsername())
                .toList();
        TournamentSummaryDTO dto = new TournamentSummaryDTO(t.getName(), t.getCity(), t.getStatus(),
                players.size(), players, players.size() * t.getEntryFee());
        return ResponseEntity.ok(dto);
    }
}
