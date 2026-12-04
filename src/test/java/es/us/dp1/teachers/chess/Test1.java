package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import es.us.dp1.teachers.chess.academy.AcademyService;
import es.us.dp1.teachers.chess.academy.CoachRepository;
import es.us.dp1.teachers.chess.academy.Course;
import es.us.dp1.teachers.chess.academy.CourseLevel;
import es.us.dp1.teachers.chess.academy.CourseRepository;

@DataJpaTest
public class Test1 {

    @Autowired
    CourseRepository courseRepository;

    @Autowired
    CoachRepository coachRepository;

    private List<Integer> ids(List<Course> courses) {
        return courses.stream().map(Course::getId).toList();
    }

    @Test
    void test1FiltersByLevelAndRate() {
        assertEquals(List.of(6, 1, 2),
                ids(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.BEGINNER, 40.0, 0)),
                "Cursos BEGINNER de entrenadores con tarifa <= 40, ordenados por nº de alumnos desc.");
    }

    @Test
    void test1RateIsInclusive() {
        assertEquals(List.of(6, 1),
                ids(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.BEGINNER, 25.0, 0)));
    }

    @Test
    void test1MinStudents() {
        assertEquals(List.of(3, 4, 7),
                ids(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.INTERMEDIATE, 100.0, 0)));
        assertEquals(List.of(3, 4),
                ids(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.INTERMEDIATE, 100.0, 1)));
        assertEquals(List.of(3),
                ids(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.INTERMEDIATE, 100.0, 3)));
    }

    @Test
    void test1NoResults() {
        assertTrue(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.ADVANCED, 50.0, 0).isEmpty());
        assertTrue(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.BEGINNER, 100.0, 6).isEmpty());
    }

    @Test
    void test1ServiceDelegatesToRepository() throws Exception {
        AcademyService service = new AcademyService(coachRepository, courseRepository);
        Method m = Arrays.stream(service.getClass().getMethods())
                .filter(x -> x.getName().equals("getCoursesByLevelAndMaxCoachRate"))
                .findFirst().orElse(null);
        assertNotNull(m, "Debe existir el método getCoursesByLevelAndMaxCoachRate en AcademyService");
        Object result = m.invoke(service, CourseLevel.BEGINNER, 40.0, 0);
        assertEquals(courseRepository.findCoursesByLevelAndMaxCoachRate(CourseLevel.BEGINNER, 40.0, 0), result);
    }
}
