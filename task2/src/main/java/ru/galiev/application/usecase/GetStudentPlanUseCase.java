package ru.galiev.application.usecase;

import ru.galiev.domain.model.*;
import ru.galiev.domain.repository.*;
import java.util.List;
public class GetStudentPlanUseCase {
    private StudentRepository students;
    private CourseRepository courses;
    private StudyPlanRepository plans;
    public GetStudentPlanUseCase(StudentRepository students, CourseRepository courses, StudyPlanRepository plans) {
        this.students = students; this.courses = courses; this.plans = plans;
    }
    public List<Course> execute(String email) { if (email == null || email.isBlank()) throw new IllegalArgumentException("Укажите email студента.");
        students.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("Студент не найден."));
        return plans.findByStudentEmail(email).stream()
                .map(e -> courses.findById(e.getCourseId()).orElseThrow(() -> new IllegalStateException("Курс из плана не найден.")))
                .toList(); }
}
