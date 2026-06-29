package pe.edu.vallegrande.Student.application.port.out;

import pe.edu.vallegrande.Student.domain.model.Course;
import reactor.core.publisher.Mono;

public interface ProductoClientPort {
    Mono<Course> getCourseById(Long courseId);
}
