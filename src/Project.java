import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Проект.
 *
 * Шаг 2 (атрибуты): name, starting date, end date.
 * Связан с ResearchAssociate классом-ассоциацией Participation (часы).
 */
public class Project {

    private final String name;

    private final LocalDate start;

    private final LocalDate end;

    /** Участия сотрудников в проекте. */
    private final List<Participation> participations = new ArrayList<>();

    private static int nextId = 1;

    private final int id;

    public Project(String name, LocalDate start, LocalDate end) {
        this.id = nextId++;
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void addParticipation(Participation participation) {
        participations.add(participation);
    }

    public List<Participation> getParticipations() {
        return Collections.unmodifiableList(participations);
    }

    /** Суммарная трудоёмкость проекта по всем участникам (часов). */
    public int getTotalHours() {
        int total = 0;
        for (Participation p : participations) {
            total += p.getHours();
        }
        return total;
    }
}
