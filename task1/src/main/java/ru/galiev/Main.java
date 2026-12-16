package ru.galiev;

import ru.galiev.repository.*;
import ru.galiev.service.StudyCenterService;
import ru.galiev.view.ConsoleApplication;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        var service = new StudyCenterService(new StudentRepositoryInMemoryImpl(),
                new CourseRepositoryInMemoryImpl(), new StudyPlanRepositoryInMemoryImpl());
        new ConsoleApplication(service, new Scanner(System.in), "student@example.com").run();
    }
}
