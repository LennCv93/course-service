package pe.tecsup.project.lms.course_service.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.tecsup.project.lms.course_service.application.CreateCourseUseCaseImpl;
import pe.tecsup.project.lms.course_service.application.FindCourseByIdUseCaseImpl;
import pe.tecsup.project.lms.course_service.application.GetAllCoursesUseCaseImpl;
import pe.tecsup.project.lms.course_service.application.usecases.CreateCourseUseCase;
import pe.tecsup.project.lms.course_service.application.usecases.FindCourseByIdUseCase;
import pe.tecsup.project.lms.course_service.application.usecases.GetAllCoursesUseCase;
import pe.tecsup.project.lms.course_service.domain.repository.CourseRepository;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateCourseUseCase createCourseUseCase(CourseRepository courseRepository) {
        return new CreateCourseUseCaseImpl(courseRepository);
    }

    @Bean
    public FindCourseByIdUseCase findCourseByIdUseCase(CourseRepository courseRepository) {
        return new FindCourseByIdUseCaseImpl(courseRepository);
    }

    @Bean
    public GetAllCoursesUseCase getAllCoursesUseCase(CourseRepository courseRepository) {
        return new GetAllCoursesUseCaseImpl(courseRepository);
    }

}
