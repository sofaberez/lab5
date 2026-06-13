package command;

/**
 * Сохраняет коллекцию в CSV-файл.
 */
public class SaveCommand implements Command {
    @Override
    public String name() {
        return "save";
    }

    @Override
    public String description() {
        return "сохранить коллекцию в файл";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {

        if (arguments != null && !arguments.isBlank()) {
            return CommandResult.message("Ошибка: команда save не принимает аргументов");
        }

        boolean success = context.getStorage().save(context.getManager().getCollection(), context.getFilePath());
        if (success) {
            return CommandResult.message("Сохранение выполнено");
        } else {
            return CommandResult.message("Сохранение не удалось (см. ошибки выше)");
        }
    }
}
