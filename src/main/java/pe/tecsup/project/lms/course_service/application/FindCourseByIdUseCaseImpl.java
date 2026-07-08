package pe.tecsup.project.lms.course_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.course_service.application.usecases.FindCourseByIdUseCase;
import pe.tecsup.project.lms.course_service.domain.model.Course;
import pe.tecsup.project.lms.course_service.domain.repository.CourseRepository;

@RequiredArgsConstructor
public class FindCourseByIdUseCaseImpl implements FindCourseByIdUseCase {

    public final CourseRepository courseRepository;

    @Override
    public Course execute(Long id) {
        return courseRepository.findById(id);
    }
}
