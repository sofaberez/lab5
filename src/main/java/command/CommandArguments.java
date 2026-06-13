package command;

/**
 * Общие методы для команд.
 */
public class CommandArguments {
    private CommandArguments() {
    }

    public static long parsePositiveLong(String text, String argumentName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Нужен аргумент " + argumentName);
        }

        try {
            long value = Long.parseLong(text.trim());
            if (value <= 0) {
                throw new IllegalArgumentException(argumentName + " должен быть больше 0");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(argumentName + " должен быть целым числом");
        }
    }
}