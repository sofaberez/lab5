package model;

/**
 * Почтовый адрес организации.
 */
public class Address implements Comparable<Address> {
    private String street;
    private String zipCode;

    /**
     * Создает адрес.
     */
    public Address(String street, String zipCode) {
        if (zipCode == null) {
            throw new IllegalArgumentException("zipCode не может быть null");
        }
         if (zipCode.length() > 26) {
             throw new IllegalArgumentException("длина строки zipCode не должна быть больше 26");
         }

         this.street = street;
         this.zipCode = zipCode;
    }

    public String getStreet() {
        return street;
    }

    public String getZipCode() {
        return zipCode;
    }

    /**
     * Сравнивает адреса сначала по zipCode, потом по street.
     */
    @Override
    public int compareTo(Address other) {
        if (other == null) {
            return 1;
        }

        int zipResult = this.zipCode.compareTo(other.zipCode);
        if (zipResult != 0) {
            return zipResult;
        }

        if (this.street == null && other.street == null) {
            return 0;
        }
        if (this.street == null) {
            return -1;
        }
        if (other.street == null) {
            return 1;
        }
        return this.street.compareTo(other.street);
    }

    @Override
    public String toString() {
        return "Address{street='" + street + "', zipCode='" + zipCode + "'}";
    }


}
