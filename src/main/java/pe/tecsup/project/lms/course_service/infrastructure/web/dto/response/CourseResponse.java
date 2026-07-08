package pe.tecsup.project.lms.course_service.infrastructure.web.dto.response;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Builder
public class CourseResponse {
    public Long id;
    public String name;
    public String instructor;
    public String status;
    public BigDecimal price;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
}
