package command;

import model.Organization;

/**
 * Выводит элементы по возрастанию.
 */
public class PrintAscendingCommand implements Command {
    @Override
    public String name() {
        return "print_ascending";
    }

    @Override
    public String description() {
        return "вывести элементы в порядке возрастания";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        StringBuilder builder = new StringBuilder();
        for (Organization organization : context.getManager().ascending()) {
            builder.append(organization).append(System.lineSeparator());
        }
        return builder.length() == 0
                ? CommandResult.message("Коллекция пустая")
                : CommandResult.message(builder.toString());
    }
}
