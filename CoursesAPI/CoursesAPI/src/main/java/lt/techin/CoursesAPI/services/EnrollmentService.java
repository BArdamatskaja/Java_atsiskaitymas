package lt.techin.CoursesAPI.services;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.Enrollment;
import lt.techin.CoursesAPI.entity.Student;
import lt.techin.CoursesAPI.repositories.CourseRepository;
import lt.techin.CoursesAPI.repositories.EnrollmentRepository;
import lt.techin.CoursesAPI.repositories.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public Enrollment enroll(Long courseId,Long studentId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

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
