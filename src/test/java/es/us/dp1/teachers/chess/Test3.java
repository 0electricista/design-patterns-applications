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

import es.us.dp1.teachers.chess.shop.Product;
import es.us.dp1.teachers.chess.shop.stock.AcceptsZeroStockManager;
import es.us.dp1.teachers.chess.shop.stock.AlwaysOutOfStockManager;
import es.us.dp1.teachers.chess.shop.stock.DecrementsBeforeCheckStockManager;
import es.us.dp1.teachers.chess.shop.stock.NoDecrementStockManager;
import es.us.dp1.teachers.chess.shop.stock.OffByOneStockManager;
import es.us.dp1.teachers.chess.shop.stock.OutOfStockException;
import es.us.dp1.teachers.chess.shop.stock.StockManager;
import es.us.dp1.teachers.chess.shop.stock.StockManagerTest;
import es.us.dp1.teachers.chess.shop.stock.ValidStockManager;

/**
 * Corrector del ejercicio 3. NO lo modifique.
 * Ejecuta sus pruebas de StockManagerTest contra la implementación correcta
 * (deben pasar todas) y contra cada implementación defectuosa (alguna debe fallar).
 */
public class Test3 {

    static class CountingManager implements StockManager {
        private final StockManager delegate;
        int runs = 0;

        CountingManager(StockManager delegate) {
            this.delegate = delegate;
        }

        @Override
        public void reserve(Product product, int quantity) throws OutOfStockException {
            runs++;
            delegate.reserve(product, quantity);
        }
    }

    static Stream<Arguments> implementations() {
        return Stream.of(
                Arguments.of(new ValidStockManager(), false),
                Arguments.of(new OffByOneStockManager(), true),
                Arguments.of(new NoDecrementStockManager(), true),
                Arguments.of(new AcceptsZeroStockManager(), true),
                Arguments.of(new DecrementsBeforeCheckStockManager(), true),
                Arguments.of(new AlwaysOutOfStockManager(), true));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("implementations")
    void test3StudentTestsDetectFaultyImplementations(StockManager implementation, boolean shouldFail) {
        StockManagerTest studentTests = new StockManagerTest();
        CountingManager counting = new CountingManager(implementation);
        studentTests.setManager(counting);

        int executed = 0;
        boolean failureDetected = false;
        String message = "Sus pruebas no detectan el fallo de la implementación "
                + implementation.getClass().getSimpleName();

        for (Method method : StockManagerTest.class.getDeclaredMethods()) {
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
            fail("No ha definido ningún método anotado con @Test en StockManagerTest");
        if (counting.runs == 0)
            fail("Sus pruebas no invocan al gestor de stock (atributo 'manager')");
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
