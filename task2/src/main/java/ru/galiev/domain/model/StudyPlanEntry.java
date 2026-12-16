package ru.galiev.domain.model;

import java.time.LocalDateTime;
public class StudyPlanEntry {
    private String studentEmail;
    private long courseId;
    private LocalDateTime createdAt;
    public StudyPlanEntry(String studentEmail, long courseId, LocalDateTime createdAt) {
        this.studentEmail = studentEmail; this.courseId = courseId; this.createdAt = createdAt;
    }
    public String getStudentEmail() { return studentEmail; }
    public long getCourseId() { return courseId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
