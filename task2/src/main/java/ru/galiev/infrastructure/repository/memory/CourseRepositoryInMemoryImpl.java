package ru.galiev.infrastructure.repository.memory;

import ru.galiev.domain.model.Course;
import ru.galiev.domain.repository.CourseRepository;
import java.util.*;
public class CourseRepositoryInMemoryImpl implements CourseRepository {
    private List<Course> courses = List.of(new Course(1, "Java"), new Course(2, "Базы данных"), new Course(3, "Компьютерные сети"));
    public List<Course> findAll() { return List.copyOf(courses); }
    public Optional<Course> findById(long id) { return courses.stream().filter(c -> c.getId() == id).findFirst(); }
}
