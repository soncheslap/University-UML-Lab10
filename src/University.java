import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Университетская информационная система (корневой класс модели).
 *
 * Шаг 3 (композиция): «Университет состоит из множества факультетов»
 * -> University *-- Faculty.
 */
public class University {

    private final String name;

    /** Факультеты университета (композиция). */
    private final List<Faculty> faculties = new ArrayList<>();

    /** Все проекты, в которых участвуют научные сотрудники. */
    private final List<Project> projects = new ArrayList<>();

    /** Все учебные курсы университета. */
    private final List<Course> courses = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Faculty addFaculty(String name) {
        Faculty faculty = new Faculty(name);
        faculties.add(faculty);
        return faculty;
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Faculty> getFaculties() {
        return Collections.unmodifiableList(faculties);
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    /**
     * «Общее число сотрудников известно» — собираем всех сотрудников
     * по кафедрам (научный персонал) и по деканам (административный
     * персонал учитывается через счётчик Employee.getCounter()).
     */
    public int getNumberOfEmployees() {
        return Employee.getCounter();
    }

    /** Все сотрудники университета: деканы + научный персонал кафедр. */
    public List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (Faculty faculty : faculties) {
            if (faculty.getDean() != null
                    && !employees.contains(faculty.getDean())) {
                employees.add(faculty.getDean());
            }
            for (Institute institute : faculty.getInstitutes()) {
                for (ResearchAssociate ra
                        : institute.getResearchAssociates()) {
                    if (!employees.contains(ra)) {
                        employees.add(ra);
                    }
                }
            }
        }
        return employees;
    }

    public Employee findEmployeeBySsNo(int ssNo) {
        for (Employee employee : getEmployees()) {
            if (employee.getSsNo() == ssNo) {
                return employee;
            }
        }
        return null;
    }

    public Project findProjectById(int id) {
        for (Project project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }

    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }
}
