/**
 * Административный персонал.
 *
 * Шаг 3 (обобщение): «Существует различие между научным (research)
 * и административным персоналом (administrative personal)»
 * -> generalization AdministrativeEmployee --|> Employee.
 */
public class AdministrativeEmployee extends Employee {

    public AdministrativeEmployee(String name, String email) {
        super(name, email);
    }

    @Override
    public String getTypeName() {
        return "административный";
    }
}
