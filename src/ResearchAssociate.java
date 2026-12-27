import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Научный сотрудник.
 *
 * Шаг 3 (обобщение): research --|> employee.
 * Шаг 3 (агрегация): «Каждый научный сотрудник прикреплён по крайней мере
 * к одной из кафедр» -> Institute o-- ResearchAssociate.
 * Шаг 3 (ассоциация с классом-ассоциацией): «каждый научный сотрудник
 * может быть вовлечён в проекты (project) на определённое количество часов»
 * -> класс Participation связывает ResearchAssociate и Project.
 */
public class ResearchAssociate extends Employee {

    /** Область исследований. */
    private String fieldOfStudy;

    /** Участия в проектах (ссылки на объекты Participation). */
    private final List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(String name, String email, String fieldOfStudy) {
        super(name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    /**
     * Вовлечь сотрудника в проект на заданное количество часов.
     * Создаёт объект класса-ассоциации Participation.
     */
    public void participateInProject(Project project, int hours) {
        Participation participation = new Participation(this, project, hours);
        participations.add(participation);
        project.addParticipation(participation);
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    /** Суммарная занятость сотрудника в проектах (часов). */
    public int getTotalHours() {
        int total = 0;
        for (Participation p : participations) {
            total += p.getHours();
        }
        return total;
    }

    @Override
    public String getTypeName() {
        return "научный";
    }
}
