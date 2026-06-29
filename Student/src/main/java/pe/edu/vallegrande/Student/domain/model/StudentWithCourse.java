package pe.edu.vallegrande.Student.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentWithCourse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Long courseId;
    @Builder.Default
    private String status = "A";
    private Course course;
}
