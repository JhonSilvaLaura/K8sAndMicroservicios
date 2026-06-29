package pe.edu.vallegrande.Course.infrastructure.adapter.out.persistency;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.Course.domain.model.Course;

@Repository
public interface CourseRepository extends ReactiveCrudRepository<Course, Long> {
}
