package pe.edu.vallegrande.Student.infrastructure.adapter.in.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.Student.application.port.in.StudentServicePort;
import pe.edu.vallegrande.Student.domain.model.Student;
import pe.edu.vallegrande.Student.domain.model.StudentWithCourse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentRest {
    
    private final StudentServicePort studentServicePort;
    
    @GetMapping
    public Flux<Student> getAllStudents() {
        log.info("REST request to get all students");
        return studentServicePort.getAllStudents();
    }
    
    @GetMapping("/{id}")
    public Mono<Student> getStudentById(@PathVariable String id) {
        log.info("REST request to get student by id: {}", id);
        return studentServicePort.getStudentById(id);
    }
    
    @GetMapping("/{id}/with-course")
    public Mono<StudentWithCourse> getStudentWithCourse(@PathVariable String id) {
        log.info("REST request to get student with course by id: {}", id);
        return studentServicePort.getStudentWithCourse(id);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Student> createStudent(@Valid @RequestBody Student student) {
        log.info("REST request to create student: {} {}", student.getFirstName(), student.getLastName());
        return studentServicePort.createStudent(student);
    }
    
    @PutMapping("/{id}")
    public Mono<Student> updateStudent(@PathVariable String id, @Valid @RequestBody Student student) {
        log.info("REST request to update student with id: {}", id);
        return studentServicePort.updateStudent(id, student);
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteStudent(@PathVariable String id) {
        log.info("REST request to delete student with id: {}", id);
        return studentServicePort.deleteStudent(id);
    }
}
