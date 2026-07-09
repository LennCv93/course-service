package pe.tecsup.project.lms.course_service.infrastructure.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.tecsup.project.lms.course_service.application.usecases.CreateCourseUseCase;
import pe.tecsup.project.lms.course_service.application.usecases.FindCourseByIdUseCase;
import pe.tecsup.project.lms.course_service.application.usecases.GetAllCoursesUseCase;
import pe.tecsup.project.lms.course_service.domain.model.Course;
import pe.tecsup.project.lms.course_service.infrastructure.web.dto.request.CourseRequest;
import pe.tecsup.project.lms.course_service.infrastructure.web.dto.response.AllCoursesResponse;
import pe.tecsup.project.lms.course_service.infrastructure.web.dto.response.CourseResponse;
import pe.tecsup.project.lms.course_service.infrastructure.web.dto.response.PublishResponse;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    public final CreateCourseUseCase createCourseUseCase;
    public final FindCourseByIdUseCase findCourseByIdUseCase;
    public final GetAllCoursesUseCase getAllCoursesUseCase;

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@RequestBody CourseRequest request) {
        Course course = createCourseUseCase.execute(request.name, request.instructor, request.status, request.price);

        return ResponseEntity.ok(CourseResponse.builder()
                .id(course.id)
                .name(course.name)
                .instructor(course.instructor)
                .status(course.status)
                .price(course.price)
                .createdAt(course.createdAt).
                updatedAt(course.updatedAt)
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> findCourse(@PathVariable Long id) {
        Course course = findCourseByIdUseCase.execute(id);

        return ResponseEntity.ok(CourseResponse.builder()
                .id(course.id)
                .name(course.name)
                .instructor(course.instructor)
                .status(course.status)
                .price(course.price)
                .createdAt(course.createdAt).
                updatedAt(course.updatedAt)
                .build());
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<PublishResponse> publish(@PathVariable Long id) {

        Course course = findCourseByIdUseCase.execute(id);

        log.info("Publish course: {}", course.name);

        return ResponseEntity.ok(PublishResponse.builder().status("Ok").build());
    }

    @GetMapping
    public ResponseEntity<AllCoursesResponse> getCourses() {
        return ResponseEntity.ok(AllCoursesResponse.builder()
                .courses(getAllCoursesUseCase.getCourses().stream()
                                .map(course ->
                                                CourseResponse.builder()
                                                        .id(course.id)
                                                        .name(course.name)
                                                        .instructor(course.instructor)
                                                        .status(course.status)
                                                        .price(course.price)
                                                        .createdAt(course.createdAt).
                                                        updatedAt(course.updatedAt)
                                                        .build())
                                .toList()
                ).build()
        );
    }
}
