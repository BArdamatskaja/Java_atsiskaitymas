package lt.techin.CoursesAPI.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponseDto {
    private Long id;
    private String name;
    private String lastName;
    private Long courseId;
}
