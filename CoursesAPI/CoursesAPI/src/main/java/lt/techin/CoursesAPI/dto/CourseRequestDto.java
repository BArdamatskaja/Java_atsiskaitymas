package lt.techin.CoursesAPI.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lt.techin.CoursesAPI.entity.CourseType;
import lt.techin.CoursesAPI.entity.User;

import java.time.LocalDate;

@Getter
@Setter
public class CourseRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    private String description;

    @NotNull(message = "Type is required")
    private CourseType type;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    private Long teacherId;
}
