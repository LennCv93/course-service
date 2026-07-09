package pe.tecsup.project.lms.course_service.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.tecsup.project.lms.course_service.domain.model.Course;
import pe.tecsup.project.lms.course_service.domain.repository.CourseRepository;
import pe.tecsup.project.lms.course_service.infrastructure.persistence.entity.CourseEntity;
import pe.tecsup.project.lms.course_service.infrastructure.persistence.mapper.CourseMapper;
import pe.tecsup.project.lms.course_service.infrastructure.persistence.repository.CourseJpaRepository;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepository {

    public final CourseJpaRepository courseJpaRepository;

    @Override
    public Course save(Course course) {
        CourseEntity entity = courseJpaRepository.save(CourseMapper.toEntity(course));

        return CourseMapper.toDomain(entity);
    }

    @Override
    public Course findById(Long id) {
        Optional<CourseEntity> entity = courseJpaRepository.findById(id);

        if (entity.isEmpty()) throw new IllegalArgumentException("Course " + id + "not found");

        return CourseMapper.toDomain(entity.get());
    }

    @Override
    public List<Course> getCourses() {
        return courseJpaRepository
                .findAll()
                .stream().map(CourseMapper::toDomain)
                .toList();
    }
}
