package es.us.dp1.teachers.chess.academy;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, Integer> {

    List<Course> findByCoachIdOrderByStartDateAsc(Integer coachId);

    // Ejercicio 1: modifique esta consulta
    @Query("SELECT c FROM Course c")
    List<Course> findCoursesByLevelAndMaxCoachRate(CourseLevel level, Double maxRate, Integer minStudents);
}
