package ru.galiev.infrastructure.repository.db;

import ru.galiev.domain.model.StudyPlanEntry;
import ru.galiev.domain.repository.StudyPlanRepository;
import java.sql.*;
import java.util.*;
public class StudyPlanRepositoryH2 implements StudyPlanRepository {
    private Connection connection;
    public StudyPlanRepositoryH2(Connection connection) { this.connection = connection; }
    public boolean contains(String email, long courseId) {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT 1 FROM study_plan WHERE student_email = ? AND course_id = ?")) {
            statement.setString(1, email); statement.setLong(2, courseId);
            try (ResultSet result = statement.executeQuery()) { return result.next(); }
        } catch (SQLException e) { throw new IllegalStateException("Не удалось проверить план обучения.", e); }
    }
    public void save(StudyPlanEntry entry) {
        try (PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO study_plan(student_email, course_id, created_at) VALUES (?, ?, ?)")) {
            statement.setString(1, entry.getStudentEmail());
            statement.setLong(2, entry.getCourseId());
            statement.setTimestamp(3, Timestamp.valueOf(entry.getCreatedAt()));
            statement.executeUpdate();
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) throw new IllegalArgumentException("Курс уже есть в плане.", e);
            throw new IllegalStateException("Не удалось сохранить курс в плане.", e);
        }
    }
    public List<StudyPlanEntry> findByStudentEmail(String email) {
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT course_id, created_at FROM study_plan WHERE student_email = ? ORDER BY created_at, course_id")) {
            statement.setString(1, email);
            try (ResultSet result = statement.executeQuery()) {
                List<StudyPlanEntry> entries = new ArrayList<>();
                while (result.next()) entries.add(new StudyPlanEntry(email, result.getLong("course_id"),
                        result.getTimestamp("created_at").toLocalDateTime()));
                return entries;
            }
        } catch (SQLException e) { throw new IllegalStateException("Не удалось загрузить план обучения.", e); }
    }
}
