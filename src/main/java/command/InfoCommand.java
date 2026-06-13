package command;

/**
 * Выводит информацию о коллекции.
 */
public class InfoCommand implements Command {
    @Override
    public String name() {
        return "info";
    }

    @Override
    public String description() {
        return "вывести информацию о коллекции";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        return CommandResult.message(context.getManager().info());
    }
}
