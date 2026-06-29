package pe.edu.vallegrande.Course.infrastructure.adapter.out.persistency;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.vallegrande.Course.application.port.out.CourseRepositoryPort;
import pe.edu.vallegrande.Course.domain.model.Course;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepositoryPort {
    
    private final CourseRepository courseRepository;
    
    @Override
    public Flux<Course> findAll() {
        return courseRepository.findAll();
    }
    
    @Override
    public Mono<Course> findById(Long id) {
        return courseRepository.findById(id);
    }
    
    @Override
    public Mono<Course> save(Course course) {
        return courseRepository.save(course);
    }
    
    @Override
    public Mono<Void> deleteById(Long id) {
        return courseRepository.deleteById(id);
    }
}
