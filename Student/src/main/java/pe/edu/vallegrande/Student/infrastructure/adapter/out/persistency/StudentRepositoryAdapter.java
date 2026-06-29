package pe.edu.vallegrande.Student.infrastructure.adapter.out.persistency;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.vallegrande.Student.application.port.out.StudentRepositoryPort;
import pe.edu.vallegrande.Student.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class StudentRepositoryAdapter implements StudentRepositoryPort {
    
    private final StudentRepository studentRepository;
    
    @Override
    public Flux<Student> findAll() {
        return studentRepository.findAll();
    }
    
    @Override
    public Mono<Student> findById(Long id) {
        return studentRepository.findById(id);
    }
    
    @Override
    public Mono<Student> save(Student student) {
        return studentRepository.save(student);
    }
    
    @Override
    public Mono<Void> deleteById(Long id) {
        return studentRepository.deleteById(id);
    }
}
