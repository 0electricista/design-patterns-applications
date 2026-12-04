package es.us.dp1.teachers.chess.academy.fees;

import es.us.dp1.teachers.chess.academy.Course;
import es.us.dp1.teachers.chess.academy.CourseLevel;

public class WrongLoyaltyThresholdCalculator implements CourseFeeCalculator {

    @Override
    public double calculateFee(Course course, int previousCourses, boolean isYouth) {
        if (course.getPrice() == null || previousCourses < 0)
            throw new IllegalArgumentException("Datos no válidos");
        double fee = course.getPrice();
        if (previousCourses > 3)
            fee = fee * 0.9;
        if (isYouth && course.getLevel() == CourseLevel.BEGINNER)
            fee = fee * 0.8;
        return fee;
    }
}
