import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Преподаватель.
 *
 * Шаг 3 (обобщение): «Некоторые научные сотрудники могут вести учебные
 * курсы (course). Тогда они называются преподавателями (lecturer)»
 * -> generalization Lecturer --|> ResearchAssociate.
 * Шаг 3 (ассоциация): Lecturer "1..*" teaches "1..*" Course.
 */
public class Lecturer extends ResearchAssociate {

    /** Курсы, которые ведёт преподаватель. */
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(String name, String email, String fieldOfStudy) {
        super(name, email, fieldOfStudy);
    }

    /**
     * Назначить преподавателю учебный курс.
     * Связь двунаправленная: курс тоже «помнит» преподавателя.
     */
    public void teach(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addLecturer(this);
        }
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    @Override
    public String getTypeName() {
        return "преподаватель";
    }
}
