package ru.galiev.service;

import ru.galiev.entities.*;
import ru.galiev.repository.*;
import java.util.List;
public class StudyCenterService {
    private StudentRepository students;
    private CourseRepository courses;
    private StudyPlanRepository plans;
    public StudyCenterService(StudentRepository students, CourseRepository courses, StudyPlanRepository plans) {
        this.students = students; this.courses = courses; this.plans = plans;
    }
    public List<Course> getAllCourses() { return courses.findAll(); }
    public void addCourseToPlan(String email, long courseId) { if (email == null || email.isBlank()) throw new IllegalArgumentException("Укажите email студента.");
        students.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("Студент не найден."));
        courses.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Курс с id " + courseId + " не найден."));
        if (plans.contains(email, courseId)) throw new IllegalArgumentException("Курс уже есть в плане.");
        plans.save(new StudyPlanEntry(email, courseId, java.time.LocalDateTime.now())); }
    public List<Course> getStudentPlan(String email) { if (email == null || email.isBlank()) throw new IllegalArgumentException("Укажите email студента.");
        students.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("Студент не найден."));
        return plans.findByStudentEmail(email).stream()
                .map(e -> courses.findById(e.getCourseId()).orElseThrow(() -> new IllegalStateException("Курс из плана не найден.")))
                .toList(); }
}
