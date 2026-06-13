package command;

/**
 * Завершает приложение без сохранения.
 */
public class ExitCommand implements Command {
    @Override
    public String name() {
        return "exit";
    }

    @Override
    public String description() {
        return "завершить программу без сохранения";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) {
        System.out.println("Программа завершена без сохранения");
        System.exit(0);
        return null;
    }
}