package es.us.dp1.teachers.chess.tournament.validation;

import java.time.LocalDate;

import es.us.dp1.teachers.chess.tournament.Tournament;

/**
 * Valida si un jugador puede inscribirse en un torneo.
 *
 * La inscripción NO es válida (se lanza InvalidRegistrationException) si:
 *  1. El torneo no está en estado OPEN.
 *  2. El torneo está completo: el número de inscripciones actuales es mayor o
 *     igual que el número máximo de jugadores (maxPlayers).
 *  3. La fecha de inscripción no es estrictamente anterior a la fecha de inicio
 *     del torneo (no se admiten inscripciones el mismo día de inicio ni después).
 *
 * En cualquier otro caso la inscripción es válida y no se lanza ninguna excepción.
 */
public interface RegistrationValidator {

    void validate(Tournament tournament, int currentRegistrations, LocalDate registrationDate)
            throws InvalidRegistrationException;
}
