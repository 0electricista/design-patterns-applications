package es.us.dp1.teachers.chess.academy.fees;

import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.academy.Course;
import es.us.dp1.teachers.chess.academy.CourseLevel;

public class CourseFeeCalculatorTest {

    // Este es el sujeto bajo prueba (SUT). NO modifique esta línea.
    CourseFeeCalculator calculator = new ValidFeeCalculator();

    // Implemente tantos métodos de prueba como considere necesarios
    @Test
    public void someTest() {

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
