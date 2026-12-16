package ru.galiev.application.usecase;

import ru.galiev.domain.model.Course;
import ru.galiev.domain.repository.CourseRepository;
import java.util.List;
public class GetAllCoursesUseCase {
    private CourseRepository courses;
    public GetAllCoursesUseCase(CourseRepository courses) { this.courses = courses; }
    public List<Course> execute() { return courses.findAll(); }
}
