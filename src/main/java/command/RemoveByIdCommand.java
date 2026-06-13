package command;

/**
 * Удаляет элемент по id.
 */
public class RemoveByIdCommand implements Command {
    @Override
    public String name() {
        return "remove_by_id";
    }

    @Override
    public String description() {
        return "удалить элемент из коллекции по id";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {

        if (arguments != null && arguments.trim().split("\\s+").length > 1) {
            return CommandResult.message("Ошибка: команда принимает только один аргумент - id");
        }

        long id = CommandArguments.parsePositiveLong(arguments, "id");

        if (context.getManager().removeById(id)) {
            return CommandResult.message("Элемент удален");
        }
        return CommandResult.message("Элемент с таким id не найден");
    }
}