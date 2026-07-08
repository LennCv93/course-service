package pe.tecsup.project.lms.course_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    public Long id;
    public String name;
    public String instructor;
    public String status;
    public BigDecimal price;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

    public static Course create(String name, String instructor, String status, BigDecimal price) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name is required");

        if (instructor == null || instructor.isBlank()) throw new IllegalArgumentException("instructor is required");

        if (status == null || status.isBlank()) throw new IllegalArgumentException("status is required");

        Course course = new Course();
        course.name = name;
        course.instructor = instructor;
        course.status = status;
        course.price = price;
        course.createdAt = LocalDateTime.now();
        course.updatedAt = LocalDateTime.now();

        return course;
    }
}
