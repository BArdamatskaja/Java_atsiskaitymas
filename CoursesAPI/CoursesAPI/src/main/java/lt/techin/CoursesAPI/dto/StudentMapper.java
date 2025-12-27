package lt.techin.CoursesAPI.dto;

import lt.techin.CoursesAPI.entity.Student;

public class StudentMapper {
    public static Student toEntity(StudentRequestDto StudentDto) {
        Student student = new Student();
        student.setName(StudentDto.getName());
        student.setLastName(StudentDto.getLastName());
        return student;
    }

    public static StudentResponseDto toDto(Student student) {
        StudentResponseDto StudnetDto = new StudentResponseDto();
        StudnetDto.setId(student.getId());
        StudnetDto.setName(student.getName());
        StudnetDto.setLastName(student.getLastName());

        if (student.getCourse() != null) {
            StudnetDto.setCourseId(student.getCourse().getId());
        }
        return StudnetDto;
    }
}
