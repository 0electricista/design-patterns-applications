package es.us.dp1.teachers.chess.tournament.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.tournament.Tournament;
import es.us.dp1.teachers.chess.tournament.TournamentStatus;

public class RegistrationValidatorTest {

    // Este es el sujeto bajo prueba (SUT). NO modifique esta línea.
    RegistrationValidator validator = new ValidRegistrationValidator();

    private static final LocalDate START = LocalDate.of(2027, 3, 1);

    // Caso válido: abierto, con plazas y antes de la fecha de inicio (detecta AlwaysReject)
    @Test
    public void validRegistrationIsAccepted() {
        Tournament t = createTournament(TournamentStatus.OPEN, 8, START);
        assertDoesNotThrow(() -> validator.validate(t, 3, START.minusDays(10)));
    }

    // Límite de capacidad: queda exactamente una plaza (detecta OffByOne si se combina con el siguiente)
    @Test
    public void lastFreeSpotIsAccepted() {
        Tournament t = createTournament(TournamentStatus.OPEN, 8, START);
        assertDoesNotThrow(() -> validator.validate(t, 7, START.minusDays(1)));
    }

    // Torneo justo completo: inscripciones == maxPlayers (detecta OffByOneCapacity y NeverReject)
    @Test
    public void fullTournamentIsRejected() {
        Tournament t = createTournament(TournamentStatus.OPEN, 8, START);
        assertThrows(InvalidRegistrationException.class, () -> validator.validate(t, 8, START.minusDays(10)));
    }

    // Torneo no abierto (detecta IgnoreStatus)
    @Test
    public void ongoingTournamentIsRejected() {
        Tournament t = createTournament(TournamentStatus.ONGOING, 8, START);
        assertThrows(InvalidRegistrationException.class, () -> validator.validate(t, 0, START.minusDays(10)));
    }

    @Test
    public void finishedTournamentIsRejected() {
        Tournament t = createTournament(TournamentStatus.FINISHED, 8, START);
        assertThrows(InvalidRegistrationException.class, () -> validator.validate(t, 0, START.minusDays(10)));
    }

    // Límite de fecha: el mismo día de inicio NO se admite (detecta SameDayAllowed)
    @Test
    public void registrationOnStartDateIsRejected() {
        Tournament t = createTournament(TournamentStatus.OPEN, 8, START);
        assertThrows(InvalidRegistrationException.class, () -> validator.validate(t, 0, START));
    }

    @Test
    public void registrationAfterStartDateIsRejected() {
        Tournament t = createTournament(TournamentStatus.OPEN, 8, START);
        assertThrows(InvalidRegistrationException.class, () -> validator.validate(t, 0, START.plusDays(1)));
    }

    // Este método NO debe modificarse
    public void setValidator(RegistrationValidator validator) {
        this.validator = validator;
    }

    // Método auxiliar para crear torneos fácilmente en sus pruebas
    private Tournament createTournament(TournamentStatus status, int maxPlayers, LocalDate startDate) {
        Tournament t = new Tournament();
        t.setName("Torneo de prueba");
        t.setStatus(status);
        t.setMaxPlayers(maxPlayers);
        t.setStartDate(startDate);
        t.setEntryFee(10.0);
        t.setCity("Sevilla");
        return t;
    }
}
