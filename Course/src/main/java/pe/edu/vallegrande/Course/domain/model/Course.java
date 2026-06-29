package pe.edu.vallegrande.Course.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotBlank;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("courses")
public class Course {
    
    @Id
    private Long id;
    
    @NotBlank(message = "Course name is required")
    private String name;
    
    private String description;
    
    private Integer credits;
}
