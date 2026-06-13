package command;

import model.Organization;

/**
 * Выводит элементы по убыванию.
 */
public class PrintDescendingCommand implements Command {
    @Override
    public String name() {
        return "print_descending";
    }

    @Override
    public String description() {
        return "вывести элементы в порядке убывания";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        StringBuilder builder = new StringBuilder();
        for (Organization organization : context.getManager().descending()) {
            builder.append(organization).append(System.lineSeparator());
        }
        return builder.length() == 0
                ? CommandResult.message("Коллекция пустая")
                : CommandResult.message(builder.toString());
    }
}
