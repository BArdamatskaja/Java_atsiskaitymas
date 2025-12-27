package lt.techin.CoursesAPI.controllers;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.entity.Enrollment;
import lt.techin.CoursesAPI.services.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses/enrollments")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/{courseId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment enroll(@PathVariable Long courseId, @RequestParam Long studentId) {
        return enrollmentService.enroll(courseId, studentId);
    }
}