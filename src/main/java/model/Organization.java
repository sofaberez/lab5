package model;

import java.time.LocalDate;

/**
 * Организация, которая хранится в коллекции.
 */
public class Organization implements Comparable<Organization> {
    private final long id;
    private final String name;
    private final Coordinates coordinates;
    private final LocalDate creationDate;
    private final Long annualTurnover;
    private final OrganizationType type;
    private final Address officialAddress;

    public Organization(
            long id,
            String name,
            Coordinates coordinates,
            LocalDate creationDate,
            Long annualTurnover,
            OrganizationType type,
            Address officialAddress
    ) {
        if (id <= 0) {
            throw new IllegalArgumentException("id должен быть больше 0");
        }
        if (name ==  null || name.isBlank()) {
            throw new IllegalArgumentException("name не может быть null или пустым");
        }
        if (coordinates == null) {
            throw new IllegalArgumentException("coordinates не может быть null");
        }
        if (creationDate == null) {
            throw new IllegalArgumentException("creationDate не может быть null");
        }
        if (annualTurnover == null || annualTurnover <= 0) {
            throw new IllegalArgumentException("annualTurnover не может быть null и должно быть больше 0");
        }

        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.annualTurnover = annualTurnover;
        this.type = type;
        this.officialAddress = officialAddress;
    }

    /**
     * Создает новую организацию с автоматически назначенными id и creationDate.
     *
     * id уже должен быть сгенерирован менеджером коллекции.
     * creationDate генерируется прямо здесь.
     */
    public static Organization createGenerated(
            long generatedId,
            String name,
            Coordinates coordinates,
            Long annualTurnover,
            OrganizationType type,
            Address officialAddress
    ) {
        return new Organization(
                generatedId,
                name,
                coordinates,
                LocalDate.now(),
                annualTurnover,
                type,
                officialAddress
        );
    }

    /**
     * Восстанавливает организацию из CSV-файла или БД.
     *
     * Здесь id и creationDate не вводятся пользователем.
     * Они уже были когда-то сгенерированы и сохранены.
     */
    public static Organization restore(
            long id,
            String name,
            Coordinates coordinates,
            LocalDate creationDate,
            Long annualTurnover,
            OrganizationType type,
            Address officialAddress
    ) {
        return new Organization(
                id,
                name,
                coordinates,
                creationDate,
                annualTurnover,
                type,
                officialAddress
        );
    }

    /**
     * Создает обновленную копию организации.
     *
     * id и creationDate остаются старыми.
     */
    public Organization withUpdatedData(
            String name,
            Coordinates coordinates,
            Long annualTurnover,
            OrganizationType type,
            Address officialAddress
    ) {
        return new Organization(
                id,
                name,
                coordinates,
                creationDate,
                annualTurnover,
                type,
                officialAddress
        );
    }

    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Coordinates getCoordinates() {
        return coordinates;
    }
    public LocalDate getCreationDate() {
        return creationDate;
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

    public static class Builder {

        private String name;
        private Coordinates coordinates;
        private Long annualTurnover;
        private OrganizationType type;
        private Address officialAddress;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder coordinates(Coordinates coordinates) {
            this.coordinates = coordinates;
            return this;
        }

        public Builder annualTurnover(Long annualTurnover) {
            this.annualTurnover = annualTurnover;
            return this;
        }

        public Builder type(OrganizationType type) {
            this.type = type;
            return this;
        }

        public Builder officialAddress(Address officialAddress) {
            this.officialAddress = officialAddress;
            return this;
        }

        /**
         * Создание новой организации.
         * id передается менеджером коллекции.
         * creationDate генерируется автоматически.
         */
        public Organization build(long generatedId) {
            return Organization.createGenerated(
                    generatedId,
                    name,
                    coordinates,
                    annualTurnover,
                    type,
                    officialAddress
            );
        }
    }

    /**
     * Сравнение по умолчанию.
     */
    @Override
    public int compareTo(Organization other) {
        int turnoverResult = this.annualTurnover.compareTo(other.annualTurnover);
        if (turnoverResult != 0) {
            return turnoverResult;
        }
        return Long.compare(this.id, other.id);
    }

    /**
     * Для HashSet считаем организации одинаковыми, если совпал id.
     */
    @Override
    public  boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Organization)) {
            return false;
        }
        Organization other = (Organization) object;
        return id == other.id;
    }

    /**
     * hashCode должен быть согласован с equals.
     */
    @Override
    public int hashCode() {
        return Long.hashCode(id);
     }

    @Override
    public String toString() {
        return "Organization{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", coordinates=" + coordinates
                + ", creationDate=" + creationDate
                + ", annualTurnover=" + annualTurnover
                + ", type=" + type
                + ", officialAddress=" + officialAddress
                + '}';
    }


}
