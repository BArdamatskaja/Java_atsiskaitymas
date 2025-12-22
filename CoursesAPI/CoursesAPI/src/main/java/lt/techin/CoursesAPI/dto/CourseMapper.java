package lt.techin.CoursesAPI.dto;

import lt.techin.CoursesAPI.entity.Course;

public class CourseMapper {
    public static Course toEntity (CourseRequestDto dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setType(dto.getType());
        course.setStartDate(dto.getStartDate());
        course.setEndDate(dto.getEndDate());
        return course;
    }

    public static CourseResponseDto toDto(Course course) {
        CourseResponseDto dto = new CourseResponseDto();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());
        dto.setType(course.getType().name());
//        dto.setTeacherId(course.getTeacher().getId());
//        dto.setTeacherName(course.getTeacher().getName());
        dto.setStartDate(course.getStartDate());
        dto.setEndDate(course.getEndDate());
        return dto;
    }
}
