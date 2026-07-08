package pe.tecsup.project.lms.course_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.course_service.application.usecases.CreateCourseUseCase;
import pe.tecsup.project.lms.course_service.domain.model.Course;
import pe.tecsup.project.lms.course_service.domain.repository.CourseRepository;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class CreateCourseUseCaseImpl implements CreateCourseUseCase {

    public final CourseRepository courseRepository;

    @Override
    public Course execute(String name, String instructor, String status, BigDecimal price) {

        Course course = Course.create(name, instructor, status, price);

        return courseRepository.save(course);
    }
}
