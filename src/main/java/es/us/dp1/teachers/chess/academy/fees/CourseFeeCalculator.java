package es.us.dp1.teachers.chess.academy.fees;

import es.us.dp1.teachers.chess.academy.Course;

/**
 * Calcula lo que debe pagar un alumno por un curso.
 *
 *  - Se parte del precio del curso (course.getPrice()).
 *  - Si el alumno ha completado 3 o más cursos anteriores (previousCourses >= 3) se aplica
 *    un 10 % de descuento por fidelidad.
 *  - Si el alumno es joven (isYouth) y el curso es de nivel BEGINNER se aplica ADEMÁS un 20 %
 *    de descuento sobre el precio ya descontado (los descuentos se encadenan, no se suman).
 *  - Si el precio del curso es null o previousCourses es negativo se lanza
 *    IllegalArgumentException.
 *
 * Ejemplo: precio 100, previousCourses = 3, isYouth = true, BEGINNER → 100 × 0.9 × 0.8 = 72.
 */
public interface CourseFeeCalculator {

    double calculateFee(Course course, int previousCourses, boolean isYouth);
}
