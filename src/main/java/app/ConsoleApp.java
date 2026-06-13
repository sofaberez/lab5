package app;

import command.Command;
import command.CommandContext;
import command.CommandRegistry;
import command.CommandResult;
import collection.CollectionManager;
import input.InputReader;
import storage.CsvStorage;

import java.nio.file.Path;
import java.util.ArrayDeque;

/**
 * Интерактивное консольное приложение.
 */
public class ConsoleApp {
    private final CollectionManager manager;
    private final CsvStorage storage;
    private final Path filePath;
    private final CommandRegistry commandRegistry;

    public ConsoleApp(CollectionManager manager, CsvStorage storage, Path filePath, CommandRegistry commandRegistry) {
        this.manager = manager;
        this.storage = storage;
        this.filePath = filePath;
        this.commandRegistry = commandRegistry;
    }

    public void runInteractive() {
        InputReader inputReader = new InputReader();
        CommandContext context = new CommandContext(
                manager,
                storage,
                filePath,
                inputReader,
                commandRegistry,
                new ArrayDeque<>()
        );

        System.out.println("Программа запущена. Введите help.");

        while (true) {
            System.out.print("> ");
            try {
                String line = inputReader.readLine();
                if (line == null) {
                    break;
                }

                CommandResult result = executeLine(context, line);
                System.out.println(result.getMessage());

                if (result.isExit()) {
                    break;
                }
            } catch (Exception exception) {
                System.out.println("Ошибка: " + exception.getMessage());
            }
        }
    }

    private CommandResult executeLine(CommandContext context, String line) throws Exception {
        line = line.trim();
        if (line.isBlank()) {
            return CommandResult.message("");
        }

        String[] parts = line.split("\\s+", 2);
        String commandName = parts[0];

        boolean hasArguments = parts.length > 1;

        if (hasArguments && !commandName.equals("execute_script")) {
            boolean takesArguments = commandName.equals("update") ||
                    commandName.equals("remove_by_id");

            if (!takesArguments) {
                return CommandResult.message("Ошибка: команда '" + commandName + "' не принимает аргументов");
            }

            if (parts.length > 2) {
                return CommandResult.message("Ошибка: команда '" + commandName + "' принимает только один аргумент");
            }
        }

        if (commandName.equals("execute_script")) {
            if (parts.length != 2) {
                return CommandResult.message("Ошибка: команда execute_script принимает ровно один аргумент - имя файла");
            }
        }
        String arguments = parts.length > 1 ? parts[1].trim() : "";

        Command command = commandRegistry.get(commandName);
        if (command == null) {
            return CommandResult.message("Неизвестная команда. Введите help.");
        }

        context.addToHistory(commandName);
        return command.execute(context, arguments);
    }
}
