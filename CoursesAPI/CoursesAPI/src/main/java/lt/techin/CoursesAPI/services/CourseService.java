package lt.techin.CoursesAPI.services;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.dto.CourseMapper;
import lt.techin.CoursesAPI.dto.CourseRequestDto;
import lt.techin.CoursesAPI.dto.CourseResponseDto;
import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.repositories.CourseRepository;
import lt.techin.CoursesAPI.repositories.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;


    public CourseResponseDto createCourse(CourseRequestDto dto) {
        Course course = CourseMapper.toEntity(dto);
        return CourseMapper.toDto(courseRepository.save(course));
    }


    public List<CourseResponseDto> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(CourseMapper::toDto)
                .toList();
    }

    public CourseResponseDto getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
        return CourseMapper.toDto(course);
    }

    public CourseResponseDto updateCourse(Long id, @Valid CourseRequestDto dto) {
        Course updated = courseRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
        updated.setName(dto.getName());
        updated.setDescription(dto.getDescription());
        updated.setType(dto.getType());
        updated.setStartDate(dto.getStartDate());
        updated.setEndDate(dto.getEndDate());

        return CourseMapper.toDto(courseRepository.save(updated));
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
        }
        courseRepository.deleteById(id);
    }

}
