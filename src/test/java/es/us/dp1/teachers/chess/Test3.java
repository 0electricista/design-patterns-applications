package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import es.us.dp1.teachers.chess.tournament.Tournament;
import es.us.dp1.teachers.chess.tournament.validation.AlwaysRejectValidator;
import es.us.dp1.teachers.chess.tournament.validation.IgnoreStatusValidator;
import es.us.dp1.teachers.chess.tournament.validation.InvalidRegistrationException;
import es.us.dp1.teachers.chess.tournament.validation.NeverRejectValidator;
import es.us.dp1.teachers.chess.tournament.validation.OffByOneCapacityValidator;
import es.us.dp1.teachers.chess.tournament.validation.RegistrationValidator;
import es.us.dp1.teachers.chess.tournament.validation.RegistrationValidatorTest;
import es.us.dp1.teachers.chess.tournament.validation.SameDayAllowedValidator;
import es.us.dp1.teachers.chess.tournament.validation.ValidRegistrationValidator;

/**
 * Corrector del ejercicio 3. NO lo modifique.
 * Ejecuta sus pruebas de RegistrationValidatorTest contra la implementación correcta
 * (deben pasar todas) y contra cada implementación defectuosa (alguna debe fallar).
 */
public class Test3 {

    static class CountingValidator implements RegistrationValidator {
        private final RegistrationValidator delegate;
        int runs = 0;

        CountingValidator(RegistrationValidator delegate) {
            this.delegate = delegate;
        }

        @Override
        public void validate(Tournament tournament, int currentRegistrations, LocalDate registrationDate)
                throws InvalidRegistrationException {
            runs++;
            delegate.validate(tournament, currentRegistrations, registrationDate);
        }
    }

    static Stream<Arguments> implementations() {
        return Stream.of(
                Arguments.of(new ValidRegistrationValidator(), false),
                Arguments.of(new AlwaysRejectValidator(), true),
                Arguments.of(new NeverRejectValidator(), true),
                Arguments.of(new IgnoreStatusValidator(), true),
                Arguments.of(new OffByOneCapacityValidator(), true),
                Arguments.of(new SameDayAllowedValidator(), true));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("implementations")
    void test3StudentTestsDetectFaultyImplementations(RegistrationValidator implementation, boolean shouldFail) {
        RegistrationValidatorTest studentTests = new RegistrationValidatorTest();
        CountingValidator counting = new CountingValidator(implementation);
        studentTests.setValidator(counting);

        int executed = 0;
        boolean failureDetected = false;
        String message = "Sus pruebas no detectan el fallo de la implementación "
                + implementation.getClass().getSimpleName();

        for (Method method : RegistrationValidatorTest.class.getDeclaredMethods()) {
            if (!method.isAnnotationPresent(org.junit.jupiter.api.Test.class))
                continue;
            if (method.getParameterCount() > 0)
                fail("Los métodos @Test no deben tener parámetros: " + method.getName());
            executed++;
            try {
                invokeAnnotated(studentTests, BeforeEach.class);
                method.setAccessible(true);
                method.invoke(studentTests);
                invokeAnnotated(studentTests, AfterEach.class);
            } catch (InvocationTargetException e) {
                if (e.getTargetException() instanceof AssertionError) {
                    failureDetected = true;
                    message = "El test " + method.getName() + " ha fallado (y no debería) con "
                            + implementation.getClass().getSimpleName() + ": "
                            + e.getTargetException().getMessage();
                } else {
                    failureDetected = true;
                    message = "El test " + method.getName() + " lanzó una excepción inesperada: "
                            + e.getTargetException();
                }
            } catch (IllegalAccessException e) {
                fail("No se pudo invocar " + method.getName());
            }
        }

        if (executed == 0)
            fail("No ha definido ningún método anotado con @Test en RegistrationValidatorTest");
        if (counting.runs == 0)
            fail("Sus pruebas no invocan al validador (atributo 'validator')");
        if (failureDetected != shouldFail)
            fail(message);
    }

    private void invokeAnnotated(Object target, Class<? extends java.lang.annotation.Annotation> annotation) {
        for (Method m : target.getClass().getDeclaredMethods()) {
            if (m.isAnnotationPresent(annotation)) {
                try {
                    m.setAccessible(true);
                    m.invoke(target);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
