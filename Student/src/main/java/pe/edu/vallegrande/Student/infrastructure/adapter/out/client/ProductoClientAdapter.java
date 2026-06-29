package pe.edu.vallegrande.Student.infrastructure.adapter.out.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.Student.application.port.out.ProductoClientPort;
import pe.edu.vallegrande.Student.domain.model.Course;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Component
public class ProductoClientAdapter implements ProductoClientPort {
    
    private final WebClient webClient;
    
    public ProductoClientAdapter(@Value("${course.service.url}") String courseServiceUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(courseServiceUrl)
                .build();
        log.info("ProductoClientAdapter initialized with baseUrl: {}", courseServiceUrl);
    }
    
    @Override
    public Mono<Course> getCourseById(Long courseId) {
        log.info("Fetching course with id: {} from Course Service", courseId);
        return webClient.get()
                .uri("/api/courses/{id}", courseId)
                .retrieve()
                .bodyToMono(Course.class)
                .timeout(Duration.ofSeconds(5))
                .doOnSuccess(course -> log.info("Successfully fetched course: {}", course.getName()))
                .doOnError(error -> log.error("Error fetching course: {}", error.getMessage()));
    }
}
