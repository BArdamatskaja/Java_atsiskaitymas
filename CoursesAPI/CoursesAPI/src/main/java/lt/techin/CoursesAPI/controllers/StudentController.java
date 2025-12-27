package lt.techin.CoursesAPI.controllers;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.dto.StudentRequestDto;
import lt.techin.CoursesAPI.dto.StudentResponseDto;
import lt.techin.CoursesAPI.entity.Student;
import lt.techin.CoursesAPI.services.StudentServices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/courses/{courseId}/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentServices studentServices;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponseDto createStudent(@RequestBody StudentRequestDto dto, @PathVariable Long courseId) {
        dto.setCourseId(courseId);
        return studentServices.createStudent(dto);        }

    @GetMapping
    public List <StudentResponseDto> getStudentsByCourse(@PathVariable Long courseId) {
        return studentServices.getStudentsByCourse(courseId);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudentFromCourse(@PathVariable Long courseId, @PathVariable Long id){
        studentServices.deleteStudentFromCourse(courseId,id);
    }
    @PutMapping("/{id}")
    public StudentResponseDto updateStudent(@PathVariable Long courseId, @PathVariable Long id, @RequestBody @Valid StudentRequestDto dto) {
        return studentServices.updateStudent(courseId, id, dto);
    }
}
