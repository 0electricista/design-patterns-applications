package es.us.dp1.teachers.chess.academy.fees;

import es.us.dp1.teachers.chess.academy.Course;
import es.us.dp1.teachers.chess.academy.CourseLevel;

public class AdditiveDiscountsCalculator implements CourseFeeCalculator {

    @Override
    public double calculateFee(Course course, int previousCourses, boolean isYouth) {
        if (course.getPrice() == null || previousCourses < 0)
            throw new IllegalArgumentException("Datos no válidos");
        double discount = 0;
        if (previousCourses >= 3)
            discount += 0.10;
        if (isYouth && course.getLevel() == CourseLevel.BEGINNER)
            discount += 0.20;
        return course.getPrice() * (1 - discount);
    }
}
