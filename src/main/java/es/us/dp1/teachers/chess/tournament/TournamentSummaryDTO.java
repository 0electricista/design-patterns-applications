package es.us.dp1.teachers.chess.tournament;

import java.util.List;

public record TournamentSummaryDTO(String tournamentName, String city, TournamentStatus status,
        int numPlayers, List<String> players, double collectedFees) {
}
