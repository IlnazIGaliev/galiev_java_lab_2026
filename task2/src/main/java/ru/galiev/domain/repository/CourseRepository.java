package ru.galiev.domain.repository;

import ru.galiev.domain.model.*;
import java.util.*;
public interface CourseRepository {
    List<Course> findAll();
    Optional<Course> findById(long id);
}
