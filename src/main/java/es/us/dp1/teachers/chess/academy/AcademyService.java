package es.us.dp1.teachers.chess.academy;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AcademyService {

    private final CoachRepository coachRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public AcademyService(CoachRepository coachRepository, CourseRepository courseRepository) {
        this.coachRepository = coachRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional(readOnly = true)
    public Optional<Coach> findCoachById(Integer id) {
        return coachRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Course> findCoursesByCoach(Integer coachId) {
        return courseRepository.findByCoachIdOrderByStartDateAsc(coachId);
    }

    @Transactional(readOnly = true)
    public List<Course> getCoursesByLevelAndMaxCoachRate(CourseLevel level, Double maxRate, Integer minStudents) {
        return courseRepository.findCoursesByLevelAndMaxCoachRate(level, maxRate, minStudents);
    }
}
