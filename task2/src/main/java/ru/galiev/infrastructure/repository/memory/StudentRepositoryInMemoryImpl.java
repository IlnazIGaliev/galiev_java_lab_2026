package ru.galiev.infrastructure.repository.memory;

import ru.galiev.domain.model.Student;
import ru.galiev.domain.repository.StudentRepository;
import java.util.*;
public class StudentRepositoryInMemoryImpl implements StudentRepository {
    private Map<String, Student> students = Map.of("student@example.com", new Student("student@example.com", "Ильназ"));
    public Optional<Student> findByEmail(String email) { return Optional.ofNullable(students.get(email)); }
}
