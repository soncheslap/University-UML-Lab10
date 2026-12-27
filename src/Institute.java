import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Кафедра (institute по терминологии задания).
 *
 * Шаг 2 (атрибуты): name, address.
 * Шаг 3 (агрегация): научные сотрудники прикреплены к кафедре,
 * но могут существовать и вне конкретной кафедры -> Institute o-- ResearchAssociate.
 */
public class Institute {

    private final String name;

    private final String address;

    /** Научные сотрудники, прикреплённые к кафедре (агрегация, 1..*). */
    private final List<ResearchAssociate> researchAssociates = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void addResearchAssociate(ResearchAssociate researchAssociate) {
        researchAssociates.add(researchAssociate);
    }

    public List<ResearchAssociate> getResearchAssociates() {
        return Collections.unmodifiableList(researchAssociates);
    }
}
