package pe.edu.vallegrande.Course.application.port.in;

import pe.edu.vallegrande.Course.domain.model.Course;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CourseServicePort {
    Flux<Course> getAllCourses();
    Mono<Course> getCourseById(Long id);
    Mono<Course> createCourse(Course course);
    Mono<Course> updateCourse(Long id, Course course);
    Mono<Void> deleteCourse(Long id);
}
