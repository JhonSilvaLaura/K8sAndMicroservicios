package pe.edu.vallegrande.Course.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.Course.application.port.in.CourseServicePort;
import pe.edu.vallegrande.Course.application.port.out.CourseRepositoryPort;
import pe.edu.vallegrande.Course.domain.model.Course;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseServicePort {
    
    private final CourseRepositoryPort courseRepositoryPort;
    
    @Override
    public Flux<Course> getAllCourses() {
        log.info("Getting all courses");
        return courseRepositoryPort.findAll();
    }
    
    @Override
    public Mono<Course> getCourseById(Long id) {
        log.info("Getting course by id: {}", id);
        return courseRepositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Course not found with id: " + id)));
    }
    
    @Override
    public Mono<Course> createCourse(Course course) {
        log.info("Creating course: {}", course.getName());
        return courseRepositoryPort.save(course);
    }
    
    @Override
    public Mono<Course> updateCourse(Long id, Course course) {
        log.info("Updating course with id: {}", id);
        return courseRepositoryPort.findById(id)
                .flatMap(existingCourse -> {
                    existingCourse.setName(course.getName());
                    existingCourse.setDescription(course.getDescription());
                    existingCourse.setCredits(course.getCredits());
                    return courseRepositoryPort.save(existingCourse);
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Course not found with id: " + id)));
    }
    
    @Override
    public Mono<Void> deleteCourse(Long id) {
        log.info("Deleting course with id: {}", id);
        return courseRepositoryPort.deleteById(id);
    }
}
