package pe.tecsup.project.lms.course_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.course_service.application.usecases.GetAllCoursesUseCase;
import pe.tecsup.project.lms.course_service.domain.model.Course;
import pe.tecsup.project.lms.course_service.domain.repository.CourseRepository;

import java.util.List;

@RequiredArgsConstructor
public class GetAllCoursesUseCaseImpl implements GetAllCoursesUseCase {

    public final CourseRepository courseRepository;

    @Override
    public List<Course> getCourses() {
        return courseRepository.getCourses();
    }
}
