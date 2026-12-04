package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import es.us.dp1.teachers.chess.academy.Course;
import es.us.dp1.teachers.chess.academy.fees.AdditiveDiscountsCalculator;
import es.us.dp1.teachers.chess.academy.fees.CourseFeeCalculator;
import es.us.dp1.teachers.chess.academy.fees.CourseFeeCalculatorTest;
import es.us.dp1.teachers.chess.academy.fees.NoLoyaltyDiscountCalculator;
import es.us.dp1.teachers.chess.academy.fees.NoValidationCalculator;
import es.us.dp1.teachers.chess.academy.fees.ValidFeeCalculator;
import es.us.dp1.teachers.chess.academy.fees.WrongLoyaltyThresholdCalculator;
import es.us.dp1.teachers.chess.academy.fees.YouthDiscountAnyLevelCalculator;

/**
 * Corrector del ejercicio 3. NO lo modifique.
 * Ejecuta sus pruebas de CourseFeeCalculatorTest contra la implementación correcta
 * (deben pasar todas) y contra cada implementación defectuosa (alguna debe fallar).
 */
public class Test3 {

    static class CountingCalculator implements CourseFeeCalculator {
        private final CourseFeeCalculator delegate;
        int runs = 0;

        CountingCalculator(CourseFeeCalculator delegate) {
            this.delegate = delegate;
        }

        @Override
        public double calculateFee(Course course, int previousCourses, boolean isYouth) {
            runs++;
            return delegate.calculateFee(course, previousCourses, isYouth);
        }
    }

    static Stream<Arguments> implementations() {
        return Stream.of(
                Arguments.of(new ValidFeeCalculator(), false),
                Arguments.of(new NoLoyaltyDiscountCalculator(), true),
                Arguments.of(new WrongLoyaltyThresholdCalculator(), true),
                Arguments.of(new YouthDiscountAnyLevelCalculator(), true),
                Arguments.of(new AdditiveDiscountsCalculator(), true),
                Arguments.of(new NoValidationCalculator(), true));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("implementations")
    void test3StudentTestsDetectFaultyImplementations(CourseFeeCalculator implementation, boolean shouldFail) {
        CourseFeeCalculatorTest studentTests = new CourseFeeCalculatorTest();
        CountingCalculator counting = new CountingCalculator(implementation);
        studentTests.setCalculator(counting);

        int executed = 0;
        boolean failureDetected = false;
        String message = "Sus pruebas no detectan el fallo de la implementación "
                + implementation.getClass().getSimpleName();

        for (Method method : CourseFeeCalculatorTest.class.getDeclaredMethods()) {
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
            fail("No ha definido ningún método anotado con @Test en CourseFeeCalculatorTest");
        if (counting.runs == 0)
            fail("Sus pruebas no invocan a la calculadora (atributo 'calculator')");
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
