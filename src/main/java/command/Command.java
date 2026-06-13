package command;

/**
 * Общий интерфейс всех пользовательских команд.
 */
public interface Command {
    /**
     * Имя команды, которое вводит пользователь.
     */
    String name();

    /**
     * Короткое описание для help.
     */
    String description();

    /**
     * Выполняет команду.
     *
     * @param context зависимости приложения
     * @param arguments аргументы из той же строки, что и команда
     * @return результат выполнения
     * @throws Exception если команда не смогла выполниться
     */
    CommandResult execute(CommandContext context, String arguments) throws Exception;
}