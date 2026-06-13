package input;

import model.Address;
import model.Coordinates;
import model.OrganizationType;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;

/**
 * Читает пользовательский ввод и проверяет его.
 */
public class InputReader {
    private final BufferedReader reader;
    private final boolean interactive;

    public InputReader() {
        this(new InputStreamReader(System.in), true);
    }

    public InputReader(Reader reader, boolean interactive) {
        this.reader = new BufferedReader(reader);
        this.interactive = interactive;
    }

    public String readLine() throws IOException {
        return reader.readLine();
    }

    private void printPrompt(String fieldName) {
        if (interactive) {
            System.out.print("Введите " + fieldName + ": ");
        }
    }

    public String readNotEmptyString(String fieldName) throws IOException {
        while (true) {
            printPrompt(fieldName);
            String line = reader.readLine();

            if (line == null) {
                throw new IOException("Ввод закончился раньше времени");
            }
            if (!line.isBlank()) {
                return line;
            }

            System.out.println("Ошибка: строка не может быть пустой");
        }
    }

    public String readNullableString(String fieldName) throws IOException {
        printPrompt(fieldName);
        String line = reader.readLine();
        if (line == null || line.isBlank()) {
            return null;
        }
        return line;
    }

    public Long readLongGreaterThanZero(String fieldName) throws IOException {
        int attempts = 0;
        while (attempts < 3) {
            attempts++;
            printPrompt(fieldName);
            String line = reader.readLine();

            if (line == null) {
                throw new IOException("Неожиданный конец ввода");
            }

            try {
                Long value = Long.parseLong(line);
                if (value > 0) {
                    return value;
                }
                System.out.println("Ошибка: число должно быть больше 0");
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: нужно ввести целое число");
            }
        }
        throw new IOException("Превышено количество попыток ввода поля " + fieldName);
    }

    public Integer readIntegerMax(String fieldName, int max) throws IOException {
        while (true) {
            printPrompt(fieldName);
            String line = reader.readLine();

            try {
                Integer value = Integer.parseInt(line);
                if (value <= max) {
                    return value;
                }
                System.out.println("Ошибка: число должно быть не больше " + max);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: нужно ввести целое число");
            }
        }
    }

    public float readFloatGreaterThan(String fieldName, float min) throws IOException {
        int attempts = 0;
        while (attempts < 5) {
            attempts++;
            printPrompt(fieldName);
            String line = reader.readLine();

            if (line == null) {
                throw new IOException("Неожиданный конец ввода");
            }

            try {
                line = line.replace(',', '.');

                if (line.contains(".")) {
                    String[] parts = line.split("\\.");
                    if (parts.length > 1 && parts[1].length() > 7) {
                        System.out.println("Предупреждение: введено много знаков после запятой, возможно округление");
                    }
                }

                float value = Float.parseFloat(line.trim());

                if (value > min) {
                    return value;
                }
                System.out.println("Ошибка: число должно быть больше " + min);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: нужно ввести дробное число");
            }
        }
        throw new IOException("Превышено количество попыток ввода поля " + fieldName);
    }

    public OrganizationType readOrganizationTypeNullable() throws IOException {
        while (true) {
            if (interactive) {
                System.out.println("Доступные type: " + Arrays.toString(OrganizationType.values()));
            }
            printPrompt("type");
            String line = reader.readLine();

            if (line == null || line.isBlank()) {
                return null;
            }

            try {
                return OrganizationType.valueOf(line.trim().toUpperCase());
            } catch (IllegalArgumentException exception) {
                System.out.println("Ошибка: такого type нет");
            }
        }
    }

    public Coordinates readCoordinates() throws IOException {
        Integer x = readIntegerMax("coordinates.x", 671);
        float y = readFloatGreaterThan("coordinates.y", -915);
        return new Coordinates(x, y);
    }

    public Address readAddressNullable() throws IOException {
        if (interactive) {
            System.out.print("Введите '+' чтобы заполнить address " + "(Enter = null): ");
        }
        String marker = reader.readLine();
        if (marker == null || marker.isBlank()) {
            return null;
        }

        String street = readNullableString("officialAddress.street");
        String zipCode;
        while (true) {
            zipCode = readNotEmptyString("officialAddress.zipCode");
            if (zipCode.length() <= 26) {
                break;
            }
            System.out.println("Ошибка: zipCode должен быть не длиннее 26 символов");
        }

        return new Address(street, zipCode);
    }

    public OrganizationDraft readOrganizationDraft() throws IOException {
        String name = readNotEmptyString("name");
        Coordinates coordinates = readCoordinates();
        Long annualTurnover = readLongGreaterThanZero("annualTurnover");
        OrganizationType type = readOrganizationTypeNullable();
        Address officialAddress = readAddressNullable();

        return new OrganizationDraft(name, coordinates, annualTurnover, type, officialAddress);
    }
}
