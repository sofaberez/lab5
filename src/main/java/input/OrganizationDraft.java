package input;

import model.Address;
import model.Coordinates;
import model.OrganizationType;

/**
 * Данные организации, которые вводит пользователь.
 * id и creationDate здесь нет, потому что они генерируются автоматически.
 */
public class OrganizationDraft {
    private String name;
    private Coordinates coordinates;
    private Long annualTurnover;
    private OrganizationType type;
    private Address officialAddress;

    public OrganizationDraft(
            String name,
            Coordinates coordinates,
            Long annualTurnover,
            OrganizationType type,
            Address officialAddress
    ) {
        this.name = name;
        this.coordinates = coordinates;
        this.annualTurnover = annualTurnover;
        this.type = type;
        this.officialAddress = officialAddress;
    }

    public String getName() {
        return name;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public Long getAnnualTurnover() {
        return annualTurnover;
    }

    public OrganizationType getType() {
        return type;
    }

    public Address getOfficialAddress() {
        return officialAddress;
    }
}
