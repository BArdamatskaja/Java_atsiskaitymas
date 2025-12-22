package lt.techin.CoursesAPI.services;
import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.Enrollment;
import lt.techin.CoursesAPI.repositories.CourseRepository;
import lt.techin.CoursesAPI.repositories.EnrollmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import lt.techin.CoursesAPI.entity.User;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
    }

    @PreAuthorize("hasRole('STUDENT')")
    public Enrollment enroll(Long courseId,  @AuthenticationPrincipal User student) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already enrolled in this course");
        }

        List<Enrollment> currentEnrollments = enrollmentRepository.findByStudent(student);
        if (currentEnrollments.size() >= 3) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot enroll in more than 3 courses");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

            return enrollmentRepository.save(enrollment);
        }
}
