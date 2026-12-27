import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Факультет.
 *
 * Шаг 3 (композиция): «Университет состоит из множества факультетов,
 * которые в свою очередь разделены на кафедры (institute)»
 * -> Faculty *-- Institute (часть не существует без факультета).
 * Шаг 3 (ассоциация): «Руководителем каждого факультета является декан
 * (dean), который является сотрудником университета»
 * -> Employee 1 -- leads -- 0..1 Faculty (роль +dean).
 */
public class Faculty {

    private final String name;

    /** Кафедры факультета (композиция, 1..*). */
    private final List<Institute> institutes = new ArrayList<>();

    /** Декан факультета (ассоциация leads, 0..1). */
    private Employee dean;

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** Факультет сам создаёт и владеет своими кафедрами (композиция). */
    public Institute addInstitute(String name, String address) {
        Institute institute = new Institute(name, address);
        institutes.add(institute);
        return institute;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public Employee getDean() {
        return dean;
    }

    public List<Institute> getInstitutes() {
        return Collections.unmodifiableList(institutes);
    }
}
