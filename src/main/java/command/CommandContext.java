package command;

import collection.CollectionManager;
import input.InputReader;
import storage.CsvStorage;

import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Объекты, которые нужны командам во время выполнения.
 */
public class CommandContext {
    private final CollectionManager manager;
    private final CsvStorage storage;
    private final Path filePath;
    private final InputReader inputReader;
    private final CommandRegistry commandRegistry;
    private final Deque<String> history;

    public CommandContext(
            CollectionManager manager,
            CsvStorage storage,
            Path filePath,
            InputReader inputReader,
            CommandRegistry commandRegistry,
            Deque<String> history
    ) {
        this.manager = manager;
        this.storage = storage;
        this.filePath = filePath;
        this.inputReader = inputReader;
        this.commandRegistry = commandRegistry;
        this.history = history;
    }

    public CollectionManager getManager() {
        return manager;
    }

    public CsvStorage getStorage() {
        return storage;
    }

    public Path getFilePath() {
        return filePath;
    }

    public InputReader getInputReader() {
        return inputReader;
    }

    public CommandRegistry getCommandRegistry() {
        return commandRegistry;
    }

    public Deque<String> getHistory() {
        return history;
    }

    public void addToHistory(String commandName) {
        history.addLast(commandName);
        while (history.size() > 7) {
            history.removeFirst();
        }
    }
}
