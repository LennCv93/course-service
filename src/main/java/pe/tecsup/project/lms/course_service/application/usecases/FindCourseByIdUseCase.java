package pe.tecsup.project.lms.course_service.application.usecases;

import pe.tecsup.project.lms.course_service.domain.model.Course;

public interface FindCourseByIdUseCase {

    Course execute(Long id);
}
