package command;

/**
 * Выводит последние 7 команд без аргументов.
 */
public class HistoryCommand implements Command {
    @Override
    public String name() {
        return "history";
    }

    @Override
    public String description() {
        return "вывести последние 7 команд";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        if (context.getHistory().isEmpty()) {
            return CommandResult.message("История пустая");
        }
        return CommandResult.message(String.join(System.lineSeparator(), context.getHistory()));
    }
}
