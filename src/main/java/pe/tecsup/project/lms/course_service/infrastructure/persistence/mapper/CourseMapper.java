package pe.tecsup.project.lms.course_service.infrastructure.persistence.mapper;

import pe.tecsup.project.lms.course_service.domain.model.Course;
import pe.tecsup.project.lms.course_service.infrastructure.persistence.entity.CourseEntity;

public class CourseMapper {

    public static CourseEntity toEntity(Course course) {
        return CourseEntity.builder()
                .name(course.name)
                .instructor(course.instructor)
                .status(course.status)
                .price(course.price)
                .createdAt(course.createdAt)
                .updatedAt(course.updatedAt)
                .build();
    }

    public static Course toDomain(CourseEntity entity) {
        return Course.builder()
                .id(entity.id)
                .name(entity.name)
                .instructor(entity.instructor)
                .status(entity.status)
                .price(entity.price)
                .createdAt(entity.createdAt)
                .updatedAt(entity.updatedAt)
                .build();
    }
}
