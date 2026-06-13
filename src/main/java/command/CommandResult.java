package command;

/**
 * Результат выполнения команды.
 */
public class CommandResult {
    private final String message;
    private final boolean exit;

    public CommandResult(String message, boolean exit) {
        this.message = message;
        this.exit = exit;
    }

    public static CommandResult message(String message) {
        return new CommandResult(message, false);
    }

    public static CommandResult exit(String message) {
        return new CommandResult(message, true);
    }

    public String getMessage() {
        return message;
    }

    public boolean isExit() {
        return exit;
    }
}
