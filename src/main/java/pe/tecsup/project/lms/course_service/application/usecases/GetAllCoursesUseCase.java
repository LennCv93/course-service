package pe.tecsup.project.lms.course_service.application.usecases;

import pe.tecsup.project.lms.course_service.domain.model.Course;

import java.util.List;

public interface GetAllCoursesUseCase {

    List<Course> getCourses();
}
