package pe.tecsup.project.lms.course_service.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.tecsup.project.lms.course_service.infrastructure.persistence.entity.CourseEntity;

public interface CourseJpaRepository extends JpaRepository<CourseEntity, Long> {}
