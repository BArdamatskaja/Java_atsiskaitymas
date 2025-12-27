package lt.techin.CoursesAPI.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
@Column(nullable = false)
    private String name;

    @NotBlank
    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
@NotNull
    @Column(nullable = false)
    private CourseType type;

@NotNull
@Column(columnDefinition = "DATE")
    private LocalDate startDate;

@NotNull
@Column(columnDefinition = "DATE")
    private LocalDate endDate;

}
