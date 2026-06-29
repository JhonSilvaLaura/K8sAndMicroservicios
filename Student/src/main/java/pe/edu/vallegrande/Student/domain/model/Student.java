package pe.edu.vallegrande.Student.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("students")
public class Student {
    
    @Id
    private Long id;
    
    @NotBlank(message = "First name is required")
    @Column("first_name")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Column("last_name")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @Column("course_id")
    private Long courseId;
    
    @Pattern(regexp = "[AI]", message = "Status must be A (Active) or I (Inactive)")
    @Builder.Default
    private String status = "A";
    
    @Column("created_at")
    private LocalDateTime createdAt;
    
    @Column("updated_at")
    private LocalDateTime updatedAt;
}
