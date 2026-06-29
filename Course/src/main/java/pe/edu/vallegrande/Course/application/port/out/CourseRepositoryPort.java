package pe.edu.vallegrande.Course.application.port.out;

import pe.edu.vallegrande.Course.domain.model.Course;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CourseRepositoryPort {
    Flux<Course> findAll();
    Mono<Course> findById(Long id);
    Mono<Course> save(Course course);
    Mono<Void> deleteById(Long id);
}
