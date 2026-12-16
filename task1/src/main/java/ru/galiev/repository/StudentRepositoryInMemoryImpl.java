package ru.galiev.repository;

import ru.galiev.entities.Student;
import ru.galiev.repository.StudentRepository;
import java.util.*;
public class StudentRepositoryInMemoryImpl implements StudentRepository {
    private Map<String, Student> students = Map.of("student@example.com", new Student("student@example.com", "Ильназ"));
    public Optional<Student> findByEmail(String email) { return Optional.ofNullable(students.get(email)); }
}
