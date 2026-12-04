package es.us.dp1.teachers.chess.academy;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, Integer> {

    List<Course> findByCoachIdOrderByStartDateAsc(Integer coachId);

    @Query("""
            SELECT c FROM Course c
            WHERE c.level = ?1
              AND c.coach.hourlyRate <= ?2
              AND SIZE(c.students) >= ?3
            ORDER BY SIZE(c.students) DESC
            """)
    List<Course> findCoursesByLevelAndMaxCoachRate(CourseLevel level, Double maxRate, Integer minStudents);
}
