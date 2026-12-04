package es.us.dp1.teachers.chess.academy.fees;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.academy.Course;
import es.us.dp1.teachers.chess.academy.CourseLevel;

public class CourseFeeCalculatorTest {

    // Este es el sujeto bajo prueba (SUT). NO modifique esta línea.
    CourseFeeCalculator calculator = new ValidFeeCalculator();

    private static final double DELTA = 0.001;

    // Sin descuentos: precio íntegro
    @Test
    public void noDiscounts() {
        assertEquals(100.0, calculator.calculateFee(createCourse(CourseLevel.INTERMEDIATE, 100.0), 0, false), DELTA);
    }

    // Valor límite de fidelidad: exactamente 3 cursos → 10 % (detecta NoLoyalty y WrongThreshold)
    @Test
    public void loyaltyDiscountWithExactlyThreeCourses() {
        assertEquals(90.0, calculator.calculateFee(createCourse(CourseLevel.ADVANCED, 100.0), 3, false), DELTA);
    }

    @Test
    public void noLoyaltyDiscountWithTwoCourses() {
        assertEquals(100.0, calculator.calculateFee(createCourse(CourseLevel.ADVANCED, 100.0), 2, false), DELTA);
    }

    // Descuento joven solo en BEGINNER (detecta YouthDiscountAnyLevel)
    @Test
    public void youthDiscountOnBeginner() {
        assertEquals(80.0, calculator.calculateFee(createCourse(CourseLevel.BEGINNER, 100.0), 0, true), DELTA);
    }

    @Test
    public void noYouthDiscountOnOtherLevels() {
        assertEquals(100.0, calculator.calculateFee(createCourse(CourseLevel.INTERMEDIATE, 100.0), 0, true), DELTA);
    }

    // Descuentos encadenados: 100 × 0.9 × 0.8 = 72, no 70 (detecta AdditiveDiscounts)
    @Test
    public void discountsAreChained() {
        assertEquals(72.0, calculator.calculateFee(createCourse(CourseLevel.BEGINNER, 100.0), 5, true), DELTA);
    }

    // Validaciones (detecta NoValidation)
    @Test
    public void negativePreviousCoursesThrows() {
        Course c = createCourse(CourseLevel.BEGINNER, 100.0);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(c, -1, false));
    }

    @Test
    public void nullPriceThrows() {
        Course c = createCourse(CourseLevel.BEGINNER, null);
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(c, 0, false));
    }

    // Este método NO debe modificarse
    public void setCalculator(CourseFeeCalculator calculator) {
        this.calculator = calculator;
    }

    // Método auxiliar para crear cursos fácilmente en sus pruebas
    private Course createCourse(CourseLevel level, Double price) {
        Course c = new Course();
        c.setTitle("Curso de prueba");
        c.setLevel(level);
        c.setPrice(price);
        return c;
    }
}
