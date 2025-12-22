package lt.techin.CoursesAPI.repositories;

import lt.techin.CoursesAPI.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
