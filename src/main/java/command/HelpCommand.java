package command;

/**
 * Выводит справку по командам.
 */
public class HelpCommand implements Command {
    @Override
    public String name() {
        return "help";
    }

    @Override
    public String description() {
        return "вывести справку по доступным командам";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        StringBuilder builder = new StringBuilder();

        for (Command command : context.getCommandRegistry().all()) {
            builder.append(command.name())
                    .append(" : ")
                    .append(command.description())
                    .append(System.lineSeparator());
        }

        return CommandResult.message(builder.toString());
    }
}