package command;

/**
 * Очищает коллекцию.
 */
public class ClearCommand implements Command {
    @Override
    public String name() {
        return "clear";
    }

    @Override
    public String description() {
        return "очистить коллекцию";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        context.getManager().clear();
        return CommandResult.message("Коллекция очищена");
    }
}