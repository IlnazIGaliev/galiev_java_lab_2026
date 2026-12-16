package ru.galiev.application.facade;

import ru.galiev.application.usecase.*;
import ru.galiev.domain.model.Course;
import java.util.List;
public class StudyCenterFacade {
    private AddCourseToPlanUseCase add;
    private GetAllCoursesUseCase all;
    private GetStudentPlanUseCase plan;
    public StudyCenterFacade(AddCourseToPlanUseCase add, GetAllCoursesUseCase all, GetStudentPlanUseCase plan) {
        this.add = add; this.all = all; this.plan = plan;
    }
    public void addCourseToPlan(String email, long id) { add.execute(email, id); }
    public List<Course> getAllCourses() { return all.execute(); }
    public List<Course> getStudentPlan(String email) { return plan.execute(email); }
}
