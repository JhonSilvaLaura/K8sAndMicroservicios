package pe.edu.vallegrande.Student.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.Student.application.port.in.StudentServicePort;
import pe.edu.vallegrande.Student.application.port.out.ProductoClientPort;
import pe.edu.vallegrande.Student.application.port.out.StudentRepositoryPort;
import pe.edu.vallegrande.Student.domain.model.Student;
import pe.edu.vallegrande.Student.domain.model.StudentWithCourse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentServicePort {
    
    private final StudentRepositoryPort studentRepositoryPort;
    private final ProductoClientPort productoClientPort;
    
    @Override
    public Flux<Student> getAllStudents() {
        log.info("Getting all students");
        return studentRepositoryPort.findAll();
    }
    
    @Override
    public Mono<Student> getStudentById(String id) {
        log.info("Getting student by id: {}", id);
        Long studentId = Long.parseLong(id);
        return studentRepositoryPort.findById(studentId)
                .switchIfEmpty(Mono.error(new RuntimeException("Student not found with id: " + id)));
    }
    
    @Override
    public Mono<StudentWithCourse> getStudentWithCourse(String id) {
        log.info("Getting student with course by id: {}", id);
        Long studentId = Long.parseLong(id);
        return studentRepositoryPort.findById(studentId)
                .flatMap(student -> {
                    log.info("Calling Course Service for courseId: {}", student.getCourseId());
                    return productoClientPort.getCourseById(student.getCourseId())
                            .map(course -> StudentWithCourse.builder()
                                    .id(student.getId())
                                    .firstName(student.getFirstName())
                                    .lastName(student.getLastName())
                                    .email(student.getEmail())
                                    .courseId(student.getCourseId())
                                    .course(course)
                                    .build())
                            .doOnError(error -> log.error("Error calling Course Service: {}", error.getMessage()))
                            .onErrorResume(error -> {
                                log.warn("Course service unavailable, returning student without course");
                                return Mono.just(StudentWithCourse.builder()
                                        .id(student.getId())
                                        .firstName(student.getFirstName())
                                        .lastName(student.getLastName())
                                        .email(student.getEmail())
                                        .courseId(student.getCourseId())
                                        .build());
                            });
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Student not found with id: " + id)));
    }
    
    @Override
    public Mono<Student> createStudent(Student student) {
        log.info("Creating student: {} {}", student.getFirstName(), student.getLastName());
        return studentRepositoryPort.save(student);
    }
    
    @Override
    public Mono<Student> updateStudent(String id, Student student) {
        log.info("Updating student with id: {}", id);
        Long studentId = Long.parseLong(id);
        return studentRepositoryPort.findById(studentId)
                .flatMap(existingStudent -> {
                    existingStudent.setFirstName(student.getFirstName());
                    existingStudent.setLastName(student.getLastName());
                    existingStudent.setEmail(student.getEmail());
                    existingStudent.setCourseId(student.getCourseId());
                    existingStudent.setStatus(student.getStatus());
                    return studentRepositoryPort.save(existingStudent);
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Student not found with id: " + id)));
    }
    
    @Override
    public Mono<Void> deleteStudent(String id) {
        log.info("Deleting student with id: {}", id);
        Long studentId = Long.parseLong(id);
        return studentRepositoryPort.deleteById(studentId);
    }
}
