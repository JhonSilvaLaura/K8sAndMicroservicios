package pe.edu.vallegrande.Student.application.port.out;

import pe.edu.vallegrande.Student.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentRepositoryPort {
    Flux<Student> findAll();
    Mono<Student> findById(Long id);
    Mono<Student> save(Student student);
    Mono<Void> deleteById(Long id);
}
