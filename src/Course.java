import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Учебный курс.
 *
 * Шаг 2 (атрибуты): unique number (id), name, weekly duration (hours).
 * Шаг 3 (ассоциация): Lecturer "1..*" teaches "1..*" Course.
 */
public class Course {

    private static int nextId = 100;

    /** Уникальный номер курса (ID). */
    private final int id;

    private final String name;

    /** Количество часов в неделю. */
    private final float hours;

    /** Преподаватели, ведущие курс. */
    private final List<Lecturer> lecturers = new ArrayList<>();

    public Course(String name, float hours) {
        this.id = nextId++;
        this.name = name;
        this.hours = hours;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getHours() {
        return hours;
    }

    public void addLecturer(Lecturer lecturer) {
        if (!lecturers.contains(lecturer)) {
            lecturers.add(lecturer);
        }
    }

    public List<Lecturer> getLecturers() {
        return Collections.unmodifiableList(lecturers);
    }
}
