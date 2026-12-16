package ru.galiev.infrastructure.repository.memory;

import ru.galiev.domain.model.StudyPlanEntry;
import ru.galiev.domain.repository.StudyPlanRepository;
import java.util.*;
public class StudyPlanRepositoryInMemoryImpl implements StudyPlanRepository {
    private List<StudyPlanEntry> entries = new ArrayList<>();
    public boolean contains(String email, long courseId) {
        return entries.stream().anyMatch(e -> e.getStudentEmail().equals(email) && e.getCourseId() == courseId);
    }
    public void save(StudyPlanEntry entry) {
        if (contains(entry.getStudentEmail(), entry.getCourseId())) throw new IllegalArgumentException("Курс уже есть в плане.");
        entries.add(entry);
    }
    public List<StudyPlanEntry> findByStudentEmail(String email) {
        return entries.stream().filter(e -> e.getStudentEmail().equals(email)).toList();
    }
}
