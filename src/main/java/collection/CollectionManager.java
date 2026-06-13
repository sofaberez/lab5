package collection;

import input.OrganizationDraft;
import model.Address;
import model.Organization;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Управляет коллекцией организаций.
 */
public class CollectionManager {
    private final HashSet<Organization> organizations;
    private final LocalDateTime initializationDate;

    public CollectionManager(Set<Organization> loadedOrganizations) {
        this.organizations = new HashSet<>();
        for (Organization organization : loadedOrganizations) {
            if (!this.organizations.add(organization)) {
                throw new IllegalArgumentException("Повтор id в начальной коллекции: " + organization.getId());
            }
        }
        this.initializationDate = LocalDateTime.now();
    }

    public Collection<Organization> getCollection() {
        return new ArrayList<>(organizations);
    }

    public String info() {
        return "Тип коллекции: " + organizations.getClass().getName() + System.lineSeparator()
                + "Дата инициализации: " + initializationDate + System.lineSeparator()
                + "Количество элементов: " + organizations.size();
    }

    public Organization add(OrganizationDraft draft) {
        Organization organization = createGeneratedOrganization(draft);
        organizations.add(organization);
        return organization;
    }

    public boolean update(long id, OrganizationDraft draft) {
        Organization old = findById(id).orElse(null);
        if (old == null) {
            return false;
        }

        organizations.remove(old);
        Organization updated = old.withUpdatedData(
                draft.getName(),
                draft.getCoordinates(),
                draft.getAnnualTurnover(),
                draft.getType(),
                draft.getOfficialAddress()
        );
        organizations.add(updated);
        return true;
    }

    public boolean removeById(long id) {
        Organization organization = findById(id).orElse(null);
        if (organization == null) {
            return false;
        }
        organizations.remove(organization);
        return true;
    }

    public void clear() {
        organizations.clear();
    }

    public boolean addIfMin(OrganizationDraft draft) {
        Organization candidate = createGeneratedOrganization(draft);

        Optional<Organization> min = organizations.stream().min(Organization::compareTo);
        if (min.isEmpty() || candidate.compareTo(min.get()) < 0) {
            organizations.add(candidate);
            return true;
        }
        return false;
    }

    public int removeLower(OrganizationDraft draft) {
        Organization candidate = createGeneratedOrganization(draft);
        int before = organizations.size();
        organizations.removeIf(organization -> organization.compareTo(candidate) < 0);
        return before - organizations.size();
    }

    public List<Organization> filterLessThanOfficialAddress(Address address) {
        List<Organization> result = new ArrayList<>();

        for (Organization organization : organizations) {
            Address current = organization.getOfficialAddress();
            if (current != null && current.compareTo(address) < 0) {
                result.add(organization);
            }
        }

        return result;
    }

    public List<Organization> ascending() {
        List<Organization> result = new ArrayList<>(organizations);
        result.sort(Organization::compareTo);
        return result;
    }

    public List<Organization> descending() {
        List<Organization> result = ascending();
        result.sort(Comparator.reverseOrder());
        return result;
    }

    public Optional<Organization> findById(long id) {
        for (Organization organization : organizations) {
            if (organization.getId() == id) {
                return Optional.of(organization);
            }
        }
        return Optional.empty();
    }

    private Organization createGeneratedOrganization(OrganizationDraft draft) {
        return Organization.createGenerated(
                generateId(),
                draft.getName(),
                draft.getCoordinates(),
                draft.getAnnualTurnover(),
                draft.getType(),
                draft.getOfficialAddress()
        );
    }

    private long generateId() {
        long max = 0;
        for (Organization organization : organizations) {
            if (organization.getId() > max) {
                max = organization.getId();
            }
        }
        return max + 1;
    }
}
