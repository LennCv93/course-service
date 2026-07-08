package pe.tecsup.project.lms.course_service.domain.repository;

import pe.tecsup.project.lms.course_service.domain.model.Course;

public interface CourseRepository {

    Course save(Course course);

    Course findById(Long id);
}
