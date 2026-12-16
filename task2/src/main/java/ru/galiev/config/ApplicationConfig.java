package ru.galiev.config;

import org.h2.tools.Server;
import ru.galiev.application.facade.StudyCenterFacade;
import ru.galiev.application.usecase.*;
import ru.galiev.domain.repository.*;
import ru.galiev.infrastructure.repository.db.StudyPlanRepositoryH2;
import ru.galiev.infrastructure.repository.memory.*;
import ru.galiev.presentation.console.ConsoleApplication;
import java.sql.*;
import java.util.Scanner;
public class ApplicationConfig implements AutoCloseable {
    private Connection connection;
    private Server webServer;
    public ConsoleApplication build() {
        StudentRepository students = new StudentRepositoryInMemoryImpl();
        CourseRepository courses = new CourseRepositoryInMemoryImpl();
        // Для хранения в памяти замените следующую строку на:
        // StudyPlanRepository plans = new StudyPlanRepositoryInMemoryImpl();
        StudyPlanRepository plans = new StudyPlanRepositoryH2(openConnection());
        var facade = new StudyCenterFacade(new AddCourseToPlanUseCase(students, courses, plans),
                new GetAllCoursesUseCase(courses), new GetStudentPlanUseCase(students, courses, plans));
        return new ConsoleApplication(facade, new Scanner(System.in), "student@example.com");
    }
    private Connection openConnection() {
        try {
            connection = DriverManager.getConnection("jdbc:h2:file:./data/study-center", "sa", "");
            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS study_plan (
                            student_email VARCHAR(255) NOT NULL,
                            course_id BIGINT NOT NULL,
                            created_at TIMESTAMP NOT NULL,
                            PRIMARY KEY (student_email, course_id)
                        )
                        """);
            }
            if (Boolean.getBoolean("h2.console")) {
                webServer = Server.createWebServer("-webPort", "8082").start();
                System.out.println("H2: http://localhost:8082; JDBC URL: jdbc:h2:file:./data/study-center; пользователь: sa; пароль пустой");
            }
            return connection;
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось открыть базу H2.", e);
        }
    }
    @Override public void close() throws SQLException {
        if (webServer != null) webServer.stop();
        if (connection != null) connection.close();
    }
}
