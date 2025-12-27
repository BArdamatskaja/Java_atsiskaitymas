package lt.techin.CoursesAPI.repositories;

import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.Enrollment;
import lt.techin.CoursesAPI.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentAndCourse(Student student, Course course);

    List<Enrollment> findByStudent(Student student);

    List<Enrollment> getByCourse(Course course);
}
