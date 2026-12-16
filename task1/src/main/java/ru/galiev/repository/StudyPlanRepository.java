package ru.galiev.repository;

import ru.galiev.entities.*;
import java.util.*;
public interface StudyPlanRepository {
    boolean contains(String email, long courseId);
    void save(StudyPlanEntry entry);
    List<StudyPlanEntry> findByStudentEmail(String email);
}
