package lt.techin.CoursesAPI.repositories;

import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.Enrollment;
import lt.techin.CoursesAPI.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentAndCourse(User student, Course course);

    List<Enrollment> findByStudent(User student);

    List<Enrollment> getByCourse(Course course);
}
