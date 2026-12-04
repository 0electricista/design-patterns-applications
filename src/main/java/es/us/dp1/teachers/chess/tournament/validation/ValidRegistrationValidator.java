package es.us.dp1.teachers.chess.tournament.validation;

import java.time.LocalDate;

import es.us.dp1.teachers.chess.tournament.Tournament;
import es.us.dp1.teachers.chess.tournament.TournamentStatus;

public class ValidRegistrationValidator implements RegistrationValidator {

    @Override
    public void validate(Tournament tournament, int currentRegistrations, LocalDate registrationDate)
            throws InvalidRegistrationException {
        if (tournament.getStatus() != TournamentStatus.OPEN)
            throw new InvalidRegistrationException("El torneo no admite inscripciones");
        if (currentRegistrations >= tournament.getMaxPlayers())
            throw new InvalidRegistrationException("El torneo está completo");
        if (!registrationDate.isBefore(tournament.getStartDate()))
            throw new InvalidRegistrationException("Fuera de plazo");
    }
}
