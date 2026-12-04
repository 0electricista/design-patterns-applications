package es.us.dp1.teachers.chess.tournament.validation;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.tournament.Tournament;
import es.us.dp1.teachers.chess.tournament.TournamentStatus;

public class RegistrationValidatorTest {

    // Este es el sujeto bajo prueba (SUT). NO modifique esta línea.
    RegistrationValidator validator = new ValidRegistrationValidator();

    // Implemente tantos métodos de prueba como considere necesarios
    @Test
    public void someTest() {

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
