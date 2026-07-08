package pe.tecsup.project.lms.course_service.infrastructure.web.controller.exception;

public record ErrorResponse(int status, String message, long timestamp){}
