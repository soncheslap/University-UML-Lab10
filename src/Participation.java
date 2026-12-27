/**
 * Класс-ассоциация (association class) между ResearchAssociate и Project.
 *
 * Шаг 3: «каждый научный сотрудник может быть вовлечён в проекты
 * на определённое количество часов (hours)» -> атрибут hours
 * нельзя отнести ни к сотруднику, ни к проекту по отдельности,
 * поэтому заводим отдельный класс Participation.
 */
public class Participation {

    private final ResearchAssociate researchAssociate;

    private final Project project;

    /** Количество часов участия в проекте. */
    private final int hours;

    public Participation(ResearchAssociate researchAssociate,
                         Project project, int hours) {
        this.researchAssociate = researchAssociate;
        this.project = project;
        this.hours = hours;
    }

    public ResearchAssociate getResearchAssociate() {
        return researchAssociate;
    }

    public Project getProject() {
        return project;
    }

    public int getHours() {
        return hours;
    }
}
