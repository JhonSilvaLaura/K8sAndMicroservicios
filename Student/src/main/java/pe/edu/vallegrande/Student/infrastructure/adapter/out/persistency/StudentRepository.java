package pe.edu.vallegrande.Student.infrastructure.adapter.out.persistency;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.Student.domain.model.Student;
import reactor.core.publisher.Flux;

@Repository
public interface StudentRepository extends ReactiveCrudRepository<Student, Long> {
    Flux<Student> findByStatus(String status);
    Flux<Student> findByCourseId(Long courseId);
}
