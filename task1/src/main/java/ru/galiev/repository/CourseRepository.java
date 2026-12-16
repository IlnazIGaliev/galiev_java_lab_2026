package ru.galiev.repository;

import ru.galiev.entities.*;
import java.util.*;
public interface CourseRepository {
    List<Course> findAll();
    Optional<Course> findById(long id);
}
