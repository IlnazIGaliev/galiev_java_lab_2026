package ru.galiev.presentation.console;

import ru.galiev.application.facade.StudyCenterFacade;
import ru.galiev.domain.model.Course;
import java.util.List;
import java.util.Scanner;
public class ConsoleApplication {
    private StudyCenterFacade service;
    private Scanner scanner;
    private String studentEmail;
    public ConsoleApplication(StudyCenterFacade service, Scanner scanner, String studentEmail) {
        this.service = service; this.scanner = scanner; this.studentEmail = studentEmail;
    }
    public void run() {
        System.out.println("Учебный центр. Студент: " + studentEmail);
        show(service.getAllCourses());
        while (true) {
            System.out.println("1 — список курсов; 2 — добавить курс; 3 — мой план; 0 — выход");
            if (!scanner.hasNextLine()) return;
            String command = scanner.nextLine().trim();
            try {
                switch (command) {
                    case "1" -> show(service.getAllCourses());
                    case "2" -> {
                        System.out.print("Введите id курса: ");
                        if (!scanner.hasNextLine()) return;
                        long id = Long.parseLong(scanner.nextLine().trim());
                        service.addCourseToPlan(studentEmail, id);
                        System.out.println("Курс добавлен в план.");
                    }
                    case "3" -> show(service.getStudentPlan(studentEmail));
                    case "0" -> { return; }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private void show(List<Course> courses) {
        if (courses.isEmpty()) System.out.println("План пока пуст.");
        for (Course course : courses) System.out.println(course);
    }
}
