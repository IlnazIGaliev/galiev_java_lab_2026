package ru.galiev.application.usecase;

import ru.galiev.domain.model.*;
import ru.galiev.domain.repository.*;
import java.util.List;
public class AddCourseToPlanUseCase {
    private StudentRepository students;
    private CourseRepository courses;
    private StudyPlanRepository plans;
    public AddCourseToPlanUseCase(StudentRepository students, CourseRepository courses, StudyPlanRepository plans) {
        this.students = students; this.courses = courses; this.plans = plans;
    }
    public void execute(String email, long courseId) { if (email == null || email.isBlank()) throw new IllegalArgumentException("Укажите email студента.");
        students.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("Студент не найден."));
        courses.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Курс с id " + courseId + " не найден."));
        if (plans.contains(email, courseId)) throw new IllegalArgumentException("Курс уже есть в плане.");
        plans.save(new StudyPlanEntry(email, courseId, java.time.LocalDateTime.now())); }
}
