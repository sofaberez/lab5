package storage;

import model.Address;
import model.Coordinates;
import model.Organization;
import model.OrganizationType;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Читает и записывает коллекцию организаций в CSV-файл.
 */
public class CsvStorage {
    private static final String HEADER = "id,name,x,y,creationDate,annualTurnover,type,street,zipCode";

    public Set<Organization> load(Path path) {
        Set<Organization> result = new HashSet<>();

        if (!Files.exists(path)) {
            System.out.println("Файл не найден, коллекция будет пустой: " + path);
            return result;
        }

        if (!Files.isReadable(path)) {
            System.out.println("Нет прав на чтение файла: " + path);
            return result;
        }

        if (!path.toString().endsWith(".csv")) {
            System.out.println("Предупреждение: файл не имеет расширения .csv: " + path);
        }

        try (
                InputStreamReader streamReader = new InputStreamReader(
                        new FileInputStream(path.toFile()),
                        StandardCharsets.UTF_8
                );
                BufferedReader reader = new BufferedReader(streamReader)
        ) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    if (line.equals(HEADER)) {
                        continue;
                    }
                }

                try {
                    Organization organization = parseOrganization(line);
                    if (!result.add(organization)) {
                        System.out.println("Повтор id в CSV, строка пропущена: " + line);
                    }
                } catch (RuntimeException exception) {
                    System.out.println("Плохая строка CSV пропущена: " + line);
                    System.out.println("Причина: " + exception.getMessage());
                }
            }
        } catch (IOException exception) {
            System.out.println("Не удалось прочитать файл: " + exception.getMessage());
        }

        return result;
    }

    public boolean save(Collection<Organization> organizations, Path path) {
        Path parent = path.getParent();
        if (parent != null && !Files.isWritable(parent)) {
            System.out.println("Нет прав на запись в директорию: " + parent);
            return false;
        }

        if (Files.exists(path) && !Files.isWritable(path)) {
            System.out.println("Нет прав на запись в файл: " + path);
            return false;
        }

        try (
                FileOutputStream fileOutputStream = new FileOutputStream(path.toFile());
                Writer writer = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8)
        ) {
            writer.write(HEADER);
            writer.write(System.lineSeparator());

            for (Organization organization : organizations) {
                writer.write(toCsvLine(organization));
                writer.write(System.lineSeparator());
            }

            writer.flush();
            System.out.println("Коллекция сохранена");
            return true;
        } catch (IOException exception) {
            System.out.println("Не удалось сохранить файл: " + exception.getMessage());
            return false;
        }
    }

    private Organization parseOrganization(String line) {
        List<String> values = CsvUtil.splitLine(line);
        if (values.size() != 9) {
            throw new IllegalArgumentException("ожидалось 9 полей, получено " + values.size());
        }

        long id = Long.parseLong(values.get(0));
        String name = values.get(1);
        Integer x = Integer.parseInt(values.get(2));
        float y = Float.parseFloat(values.get(3));
        LocalDate creationDate = LocalDate.parse(values.get(4));
        Long annualTurnover = Long.parseLong(values.get(5));

        OrganizationType type = null;
        if (!values.get(6).isBlank()) {
            type = OrganizationType.valueOf(values.get(6));
        }

        String streetValue = values.get(7);
        String zipCodeValue = values.get(8);
        Address address = null;
        if (!streetValue.isBlank() && zipCodeValue.isBlank()) {
            throw new IllegalArgumentException("street указан, но zipCode пустой");
        }
        if (!zipCodeValue.isBlank()) {
            String street = streetValue.isBlank() ? null : streetValue;
            address = new Address(street, zipCodeValue);
        }

        return Organization.restore(
                id,
                name,
                new Coordinates(x, y),
                creationDate,
                annualTurnover,
                type,
                address
        );
    }

    private String toCsvLine(Organization organization) {
        List<String> values = new ArrayList<>();
        values.add(String.valueOf(organization.getId()));
        values.add(organization.getName());
        values.add(String.valueOf(organization.getCoordinates().getX()));
        values.add(String.valueOf(organization.getCoordinates().getY()));
        values.add(String.valueOf(organization.getCreationDate()));
        values.add(String.valueOf(organization.getAnnualTurnover()));
        values.add(organization.getType() == null ? "" : organization.getType().name());

        Address address = organization.getOfficialAddress();
        values.add(address == null || address.getStreet() == null ? "" : address.getStreet());
        values.add(address == null ? "" : address.getZipCode());

        return CsvUtil.joinLine(values);
    }
}
