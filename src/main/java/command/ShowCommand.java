package command;

import model.Organization;

/**
 * Выводит все элементы коллекции.
 */
public class ShowCommand implements Command {
    @Override
    public String name() {
        return "show";
    }

    @Override
    public String description() {
        return "вывести все элементы коллекции";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {

        if (arguments != null && !arguments.isBlank()) {
            return CommandResult.message("Ошибка: команда show не принимает аргументов");
        }
        StringBuilder builder = new StringBuilder();

        for (Organization organization : context.getManager().getCollection()) {
            builder.append(organization).append(System.lineSeparator());
        }

        if (builder.isEmpty()) {
            return CommandResult.message("Коллекция пустая");
        }
        return CommandResult.message(builder.toString());
    }
}

