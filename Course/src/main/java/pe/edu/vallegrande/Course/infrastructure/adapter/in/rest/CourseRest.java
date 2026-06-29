package pe.edu.vallegrande.Course.infrastructure.adapter.in.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.Course.application.port.in.CourseServicePort;
import pe.edu.vallegrande.Course.domain.model.Course;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseRest {
    
    private final CourseServicePort courseServicePort;
    
    @GetMapping
    public Flux<Course> getAllCourses() {
        log.info("REST request to get all courses");
        return courseServicePort.getAllCourses();
    }
    
    @GetMapping("/{id}")
    public Mono<Course> getCourseById(@PathVariable Long id) {
        log.info("REST request to get course by id: {}", id);
        return courseServicePort.getCourseById(id);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Course> createCourse(@Valid @RequestBody Course course) {
        log.info("REST request to create course: {}", course.getName());
        return courseServicePort.createCourse(course);
    }
    
    @PutMapping("/{id}")
    public Mono<Course> updateCourse(@PathVariable Long id, @Valid @RequestBody Course course) {
        log.info("REST request to update course with id: {}", id);
        return courseServicePort.updateCourse(id, course);
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteCourse(@PathVariable Long id) {
        log.info("REST request to delete course with id: {}", id);
        return courseServicePort.deleteCourse(id);
    }
}
