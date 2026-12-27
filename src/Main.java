import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Демонстрационная программа «Университетская информационная система».
 *
 * Шаг 5: ввод/вывод данных (консольное меню).
 * Шаг 6: компиляция и выполнение (см. screenshots/run.png).
 *
 * Пункты меню 1–3, 6 — use case «Просмотр данных университета»,
 * пункт 4 — use case «Участвовать в проекте»,
 * пункт 5 — use case «Вести учебный курс».
 */
public class Main {

    private static final University UNIVERSITY =
            new University("Воронежский государственный университет");

    public static void main(String[] args) {
        initDemoData();
        Scanner scanner = new Scanner(System.in);

        println("=================================================================");
        println(" УНИВЕРСИТЕТСКАЯ ИНФОРМАЦИОННАЯ СИСТЕМА");
        println(" Университет: " + UNIVERSITY.getName());
        println("=================================================================");

        while (true) {
            printMenu();
            Integer choice = readInt(scanner, "Выберите пункт меню: ");
            if (choice == null) {
                println("Ввод завершён. Работа системы остановлена.");
                break;
            }
            switch (choice) {
                case 1 -> printFaculties();
                case 2 -> printEmployees();
                case 3 -> printProjects();
                case 4 -> assignParticipation(scanner);
                case 5 -> assignCourse(scanner);
                case 6 -> println("Общее число сотрудников университета: "
                        + UNIVERSITY.getNumberOfEmployees());
                case 0 -> {
                    println("Работа системы завершена.");
                    return;
                }
                default -> println("Неизвестный пункт меню, повторите ввод.");
            }
        }
    }

    // -------------------- демо-данные --------------------

    private static void initDemoData() {
        // Факультеты (композиция University *-- Faculty)
        Faculty fkn = UNIVERSITY.addFaculty(
                "Факультет компьютерных наук (ФКН)");
        Faculty phys = UNIVERSITY.addFaculty("Физический факультет (ФФ)");

        // Кафедры (композиция Faculty *-- Institute)
        Institute pm = fkn.addInstitute(
                "Кафедра прикладной математики и ИТ",
                "г. Воронеж, Московский пр., 151, к. 312");
        Institute it = fkn.addInstitute(
                "Кафедра информационных технологий",
                "г. Воронеж, Московский пр., 151, к. 405");
        Institute tf = phys.addInstitute(
                "Кафедра теоретической физики",
                "г. Воронеж, Университетская пл., 1, к. 215");

        // Сотрудники: деканы (административный персонал)
        Employee deanFkn = new AdministrativeEmployee(
                "Кузнецов Александр Сергеевич", "kuznetsov@vsu.ru");
        Employee deanPhys = new AdministrativeEmployee(
                "Иванова Елена Владимировна", "ivanova@vsu.ru");
        fkn.setDean(deanFkn);
        phys.setDean(deanPhys);

        // Научные сотрудники (агрегация Institute o-- ResearchAssociate)
        // Соколова и Козлова ведут курсы -> это преподаватели (Lecturer)
        Lecturer sokolova = new Lecturer(
                "Соколова Вера Петровна", "sokolova@vsu.ru",
                "машинное обучение");
        ResearchAssociate petrov = new ResearchAssociate(
                "Петров Дмитрий Иванович", "petrov@vsu.ru",
                "криптография");
        ResearchAssociate sidorov = new ResearchAssociate(
                "Сидоров Артём Олегович", "sidorov@vsu.ru",
                "квантовая физика");
        pm.addResearchAssociate(sokolova);
        pm.addResearchAssociate(petrov);
        tf.addResearchAssociate(sidorov);

        Lecturer kozlova = new Lecturer(
                "Козлова Мария Андреевна", "kozlova@vsu.ru",
                "биоинформатика");
        it.addResearchAssociate(kozlova);

        // Проекты
        Project library = new Project("Электронная библиотека",
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 12, 20));
        Project quantum = new Project("Квантовые вычисления",
                LocalDate.of(2026, 3, 1), LocalDate.of(2027, 2, 28));
        UNIVERSITY.addProject(library);
        UNIVERSITY.addProject(quantum);

        // Участие в проектах (класс-ассоциация Participation)
        sokolova.participateInProject(library, 40);
        petrov.participateInProject(quantum, 20);

        // Учебные курсы
        Course ml = new Course("Машинное обучение", 3.0f);
        Course bio = new Course("Биоинформатика", 2.5f);
        Course discr = new Course("Дискретная математика", 2.0f);
        UNIVERSITY.addCourse(ml);
        UNIVERSITY.addCourse(bio);
        UNIVERSITY.addCourse(discr);
        sokolova.teach(ml);
        kozlova.teach(bio);
    }

    // -------------------- меню --------------------

    private static void printMenu() {
        println("-----------------------------------------------------------------");
        println(" 1 — факультеты и кафедры          4 — участвовать в проекте");
        println(" 2 — сотрудники                     5 — вести учебный курс");
        println(" 3 — проекты и участники            6 — число сотрудников");
        println(" 0 — выход");
        println("-----------------------------------------------------------------");
    }

    private static void printFaculties() {
        println("=== ФАКУЛЬТЕТЫ И КАФЕДРЫ ===");
        for (Faculty faculty : UNIVERSITY.getFaculties()) {
            String dean = faculty.getDean() == null
                    ? "декан не назначен"
                    : "декан: " + faculty.getDean().getName();
            println(" " + faculty.getName() + ", " + dean);
            for (Institute institute : faculty.getInstitutes()) {
                println("    • " + institute.getName()
                        + " | адрес: " + institute.getAddress()
                        + " | научных сотрудников: "
                        + institute.getResearchAssociates().size());
            }
        }
    }

    private static void printEmployees() {
        println("=== СОТРУДНИКИ УНИВЕРСИТЕТА ===");
        for (Employee employee : UNIVERSITY.getEmployees()) {
            StringBuilder line = new StringBuilder("  ");
            line.append(employee);
            if (employee instanceof ResearchAssociate ra) {
                line.append("  | область: ").append(ra.getFieldOfStudy());
                if (ra instanceof Lecturer lecturer
                        && !lecturer.getCourses().isEmpty()) {
                    line.append("  | курсы: ");
                    for (Course course : lecturer.getCourses()) {
                        line.append(course.getName()).append(" ");
                    }
                }
            }
            println(line.toString());
        }
    }

    private static void printProjects() {
        println("=== ПРОЕКТЫ ===");
        for (Project project : UNIVERSITY.getProjects()) {
            println(" Проект №" + project.getId() + " «" + project.getName()
                    + "»  с " + project.getStart() + " по " + project.getEnd());
            List<Participation> participations = project.getParticipations();
            if (participations.isEmpty()) {
                println("    участников нет");
            } else {
                for (Participation participation : participations) {
                    println("    • "
                            + participation.getResearchAssociate().getName()
                            + " — " + participation.getHours() + " ч.");
                }
                println("    итого трудоёмкость: "
                        + project.getTotalHours() + " ч.");
            }
        }
    }

    // -------------------- use case «Участвовать в проекте» --------------------

    private static void assignParticipation(Scanner scanner) {
        println("=== УЧАСТВОВАТЬ В ПРОЕКТЕ ===");
        Integer ssNo = readInt(scanner, " Номер сотрудника (ssNo): ");
        if (ssNo == null) return;
        Employee employee = UNIVERSITY.findEmployeeBySsNo(ssNo);
        if (!(employee instanceof ResearchAssociate ra)) {
            println(" Сотрудник №" + ssNo
                    + " не найден или не является научным сотрудником.");
            return;
        }
        Integer projectId = readInt(scanner, " Номер проекта: ");
        if (projectId == null) return;
        Project project = UNIVERSITY.findProjectById(projectId);
        if (project == null) {
            println(" Проект №" + projectId + " не найден.");
            return;
        }
        Integer hours = readInt(scanner, " Количество часов: ");
        if (hours == null) return;

        ra.participateInProject(project, hours);
        println(" Готово: " + ra.getName() + " участвует в проекте «"
                + project.getName() + "» — " + hours + " ч.");
        println(" Трудоёмкость проекта: " + project.getTotalHours() + " ч.");
    }

    // -------------------- use case «Вести учебный курс» --------------------

    private static void assignCourse(Scanner scanner) {
        println("=== ВЕСТИ УЧЕБНЫЙ КУРС ===");
        Integer ssNo = readInt(scanner, " Номер сотрудника (ssNo): ");
        if (ssNo == null) return;
        Employee employee = UNIVERSITY.findEmployeeBySsNo(ssNo);
        if (!(employee instanceof Lecturer lecturer)) {
            println(" Сотрудник №" + ssNo
                    + " не найден или не является преподавателем.");
            return;
        }
        Integer courseId = readInt(scanner, " Номер курса (id): ");
        if (courseId == null) return;
        Course course = UNIVERSITY.findCourseById(courseId);
        if (course == null) {
            println(" Курс №" + courseId + " не найден.");
            return;
        }
        lecturer.teach(course);
        println(" Готово: " + lecturer.getName() + " ведёт курс «"
                + course.getName() + "» (" + course.getHours()
                + " ч./нед.).");
    }

    // -------------------- утилиты ввода/вывода --------------------

    private static Integer readInt(Scanner scanner, String prompt) {
        print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            println(" Ошибка: введите целое число.");
            return readInt(scanner, prompt);
        }
    }

    private static void print(String s) {
        System.out.print(s);
        System.out.flush();
    }

    private static void println(String s) {
        System.out.println(s);
        System.out.flush();
    }
}
