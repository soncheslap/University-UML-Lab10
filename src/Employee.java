/**
 * Сотрудник университета (абстрактный класс).
 *
 * Шаг 1 (классы): employee — существительное-класс.
 * Шаг 2 (атрибуты): social security number, name, e-mail.
 * Дополнительно хранится статический счётчик counter —
 * по условию «общее число сотрудников известно».
 */
public abstract class Employee {

    /** Общее число сотрудников университета. */
    private static int counter = 0;

    /** Социальный код сотрудника (выдаётся автоматически). */
    private final int ssNo;

    private String name;

    private String email;

    protected Employee(String name, String email) {
        this.ssNo = ++counter;
        this.name = name;
        this.email = email;
    }

    public static int getCounter() {
        return counter;
    }

    public int getSsNo() {
        return ssNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-22s  %-28s  %s",
                ssNo, name, email, getTypeName());
    }

    /** Тип сотрудника для вывода на консоль. */
    public abstract String getTypeName();
}
