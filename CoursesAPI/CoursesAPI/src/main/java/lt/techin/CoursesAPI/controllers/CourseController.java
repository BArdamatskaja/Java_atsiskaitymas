package lt.techin.CoursesAPI.controllers;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lt.techin.CoursesAPI.dto.CourseRequestDto;
import lt.techin.CoursesAPI.dto.CourseResponseDto;
import lt.techin.CoursesAPI.entity.Course;
import lt.techin.CoursesAPI.entity.Role;
import lt.techin.CoursesAPI.services.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.userdetails.User;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public CourseResponseDto createCourse(
//            @RequestBody @Valid CourseRequestDto dto,
//            @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal) {
//
//        lt.techin.CoursesAPI.entity.User teacher = courseService.findUserByUsername(principal.getUsername());
//
//        if (teacher.getRole() != Role.TEACHER) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only teachers can create courses");
//        }
//
//        return courseService.createCourse(dto, teacher);
//    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponseDto createCourse(
            @RequestBody @Valid CourseRequestDto dto) {

//        lt.techin.CoursesAPI.entity.User teacher = courseService.findUserByUsername(principal.getUsername());

//        if (teacher.getRole() != Role.TEACHER) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only teachers can create courses");
//        }

        return courseService.createCourse(dto);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }
    @GetMapping("/{id}")
    public CourseResponseDto getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }
    @PutMapping("/{id}")
    public CourseResponseDto updateCourse(
            @PathVariable Long id,
            @RequestBody @Valid CourseRequestDto dto
    ) {
        return courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
    }
}
