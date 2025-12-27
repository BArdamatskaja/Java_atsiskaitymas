package lt.techin.CoursesAPI.services;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.dto.StudentMapper;
import lt.techin.CoursesAPI.dto.StudentRequestDto;
import lt.techin.CoursesAPI.dto.StudentResponseDto;
import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.Student;
import lt.techin.CoursesAPI.repositories.CourseRepository;
import lt.techin.CoursesAPI.repositories.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServices {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentResponseDto createStudent(StudentRequestDto dto) {
        Course course = courseRepository.findById(dto.getCourseId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Student student = new Student();
        student.setName(dto.getName());
        student.setLastName(dto.getLastName());
        student.setCourse(course);

        student = studentRepository.save(student);

        return StudentMapper.toDto(student);
    }

    public List<StudentResponseDto> getStudentsByCourse(Long courseId) {
        return studentRepository.findByCourseId(courseId)
                .stream()
                .map(StudentMapper::toDto)
                .toList();

    }

    public void deleteStudentFromCourse(Long courseId, Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        if (!student.getCourse().getId().equals(courseId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Student does not belong to this course"
            );
        }

        studentRepository.delete(student);
    }

    public StudentResponseDto updateStudent(Long courseId, Long id, @Valid StudentRequestDto dto) {
    Student updated = studentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
        updated.setCourse(course);
    updated.setName(dto.getName());
    updated.setLastName(dto.getLastName());
    return StudentMapper.toDto(studentRepository.save(updated));
    }
}
