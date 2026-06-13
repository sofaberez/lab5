package storage;

import java.util.ArrayList;
import java.util.List;

/**
 * Маленькие методы для CSV.
 */
public class CsvUtil {
    private CsvUtil() {
    }

    public static List<String> splitLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }

        if (inQuotes) {
            throw new IllegalArgumentException("незакрытая кавычка в CSV-строке");
        }

        result.add(current.toString());
        return result;
    }

    public static String joinLine(List<String> values) {
        List<String> escaped = new ArrayList<>();
        for (String value : values) {
            escaped.add(escape(value));
        }
        return String.join(",", escaped);
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }

        boolean needQuotes = value.contains(",") || value.contains("\"") || value.contains("\n");
        String fixed = value.replace("\"", "\"\"");

        if (needQuotes) {
            return "\"" + fixed + "\"";
        }
        return fixed;
    }
}
