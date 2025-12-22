package lt.techin.CoursesAPI.services;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.dto.CourseMapper;
import lt.techin.CoursesAPI.dto.CourseRequestDto;
import lt.techin.CoursesAPI.dto.CourseResponseDto;
import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.User;
import lt.techin.CoursesAPI.repositories.CourseRepository;
import lt.techin.CoursesAPI.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;


    @PreAuthorize("hasRole('TEACHER')")
    public CourseResponseDto createCourse(CourseRequestDto dto) {
        Course course = CourseMapper.toEntity(dto);
//        course.setTeacher(teacher);
        return CourseMapper.toDto(courseRepository.save(course));
    }


    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public CourseResponseDto getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
        return CourseMapper.toDto(course);
    }

    @PreAuthorize("hasRole('TEACHER')")
    public CourseResponseDto updateCourse(Long id, @Valid CourseRequestDto dto) {
        Course updated = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course doesn't found"));
        updated.setName(dto.getName());
        updated.setDescription(dto.getDescription());
        updated.setType(dto.getType());
        updated.setStartDate(dto.getStartDate());
        updated.setEndDate(dto.getEndDate());

        return CourseMapper.toDto(courseRepository.save(updated));
    }

    @PreAuthorize("hasRole(`TEACHER`)")
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
        }
        courseRepository.deleteById(id);
    }

    public User findUserByUsername(String username) {
        if (userRepository.findByName(username).isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return userRepository.findByName(username).get();
    }
}
