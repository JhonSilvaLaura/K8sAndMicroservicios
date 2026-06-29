package pe.edu.vallegrande.Student.application.port.in;

import pe.edu.vallegrande.Student.domain.model.Student;
import pe.edu.vallegrande.Student.domain.model.StudentWithCourse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentServicePort {
    Flux<Student> getAllStudents();
    Mono<Student> getStudentById(String id);
    Mono<StudentWithCourse> getStudentWithCourse(String id);
    Mono<Student> createStudent(Student student);
    Mono<Student> updateStudent(String id, Student student);
    Mono<Void> deleteStudent(String id);
}
