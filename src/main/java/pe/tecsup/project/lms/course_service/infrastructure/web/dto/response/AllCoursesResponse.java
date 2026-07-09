package pe.tecsup.project.lms.course_service.infrastructure.web.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public class AllCoursesResponse {
    public List<CourseResponse> courses;
}
