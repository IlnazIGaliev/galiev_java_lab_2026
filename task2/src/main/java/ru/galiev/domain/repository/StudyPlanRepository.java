package ru.galiev.domain.repository;

import ru.galiev.domain.model.*;
import java.util.*;
public interface StudyPlanRepository {
    boolean contains(String email, long courseId);
    void save(StudyPlanEntry entry);
    List<StudyPlanEntry> findByStudentEmail(String email);
}
