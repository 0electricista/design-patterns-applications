package es.us.dp1.teachers.chess.academy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.us.dp1.teachers.chess.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/api/v1/coaches")
public class CoachController {

    private final AcademyService academyService;

    @Autowired
    public CoachController(AcademyService academyService) {
        this.academyService = academyService;
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<List<CourseSummaryDTO>> getCourses(@PathVariable Integer id) {
        academyService.findCoachById(id).orElseThrow(() -> new ResourceNotFoundException("Coach", "id", id));
        List<CourseSummaryDTO> result = academyService.findCoursesByCoach(id).stream()
                .map(c -> new CourseSummaryDTO(c.getTitle(), c.getLevel(), c.getStudents().size()))
                .toList();
        return ResponseEntity.ok(result);
    }
}
