package ra.demo.coursemanagement.model.response;

import ra.demo.coursemanagement.model.entity.Course;

public class CourseResponse {
    private Long id;
    private String title;
    private String status;
    private Long instructorId;
    private String instructorName;

    public CourseResponse() {
    }

    public CourseResponse(Long id, String title, String status, Long instructorId, String instructorName) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.instructorId = instructorId;
        this.instructorName = instructorName;
    }

    public static CourseResponse fromEntity(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getStatus() != null ? course.getStatus().name() : null,
                course.getInstructor() != null ? course.getInstructor().getId() : null,
                course.getInstructor() != null ? course.getInstructor().getName() : null
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }
}
