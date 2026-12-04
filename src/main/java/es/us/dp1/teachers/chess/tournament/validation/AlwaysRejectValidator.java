package es.us.dp1.teachers.chess.tournament.validation;

import java.time.LocalDate;

import es.us.dp1.teachers.chess.tournament.Tournament;
import es.us.dp1.teachers.chess.tournament.TournamentStatus;

public class AlwaysRejectValidator implements RegistrationValidator {

    @Override
    public void validate(Tournament tournament, int currentRegistrations, LocalDate registrationDate)
            throws InvalidRegistrationException {
        throw new InvalidRegistrationException("Inscripción rechazada");
    }
}
