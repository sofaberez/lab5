package app;

import collection.CollectionManager;
import command.*;
import storage.CsvStorage;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;

/**
 * Точка входа в программу.
 */
public class Main {

    public static void main(String[] args) {
        String filePathFromEnv = System.getenv("ORGANIZATIONS_FILE");
        if (filePathFromEnv == null || filePathFromEnv.isBlank()) {
            System.err.println("Ошибка: переменная окружения ORGANIZATIONS_FILE не установлена");
            return;
        }
        Path filePath = Paths.get(filePathFromEnv);
        System.out.println("Используем файл: " + filePath);

        CsvStorage storage = new CsvStorage();
        Set<model.Organization> loaded = storage.load(filePath);
        System.out.println("Загружено организаций: " + loaded.size());

        CollectionManager manager = new CollectionManager(loaded);

        CommandRegistry registry = createCommandRegistry();

        ConsoleApp app = new ConsoleApp(manager, storage, filePath, registry);
        app.runInteractive();

        System.out.println("Работа программы завершена.");
    }

    private static CommandRegistry createCommandRegistry() {
        CommandRegistry registry = new CommandRegistry();
        registry.register(new HelpCommand());
        registry.register(new InfoCommand());
        registry.register(new ShowCommand());
        registry.register(new AddCommand());
        registry.register(new UpdateCommand());
        registry.register(new RemoveByIdCommand());
        registry.register(new ClearCommand());
        registry.register(new SaveCommand());
        registry.register(new ExecuteScriptCommand());
        registry.register(new ExitCommand());
        registry.register(new AddIfMinCommand());
        registry.register(new RemoveLowerCommand());
        registry.register(new HistoryCommand());
        registry.register(new FilterLessThanOfficialAddressCommand());
        registry.register(new PrintAscendingCommand());
        registry.register(new PrintDescendingCommand());
        return registry;
    }
}