package pe.tecsup.project.lms.course_service.application.usecases;

import pe.tecsup.project.lms.course_service.domain.model.Course;

import java.math.BigDecimal;

public interface CreateCourseUseCase {

    Course execute(String name, String instructor, String status, BigDecimal price);
}
