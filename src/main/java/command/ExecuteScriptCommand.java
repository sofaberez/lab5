package command;

import input.InputReader;
import java.nio.file.Files;
import java.io.FileReader;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

/**
 * Выполняет команды из файла.
 */
public class ExecuteScriptCommand implements Command {
    private final Set<Path> runningScripts = new HashSet<>();

    @Override
    public String name() {
        return "execute_script";
    }

    @Override
    public String description() {
        return "считать и исполнить скрипт из файла";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) throws Exception {
        if (arguments == null || arguments.isBlank()) {
            return CommandResult.message("Нужно имя файла скрипта");
        }

        Path scriptPath = Path.of(arguments).toAbsolutePath().normalize();

        if (runningScripts.contains(scriptPath)) {
            return CommandResult.message("Рекурсивный запуск скрипта запрещен");
        }

        if (!Files.isReadable(scriptPath)) {
            return CommandResult.message("Нет прав на чтение скрипта: " + scriptPath);
        }

        runningScripts.add(scriptPath);
        try (FileReader fileReader = new FileReader(scriptPath.toFile())) {
            InputReader scriptInput = new InputReader(fileReader, false);

            CommandContext scriptContext = new CommandContext(
                    context.getManager(),
                    context.getStorage(),
                    context.getFilePath(),
                    scriptInput,
                    context.getCommandRegistry(),
                    context.getHistory()
            );

            String line;
            StringBuilder output = new StringBuilder();
            boolean shouldExit = false;
            while ((line = scriptInput.readLine()) != null) {
                output.append("$ ").append(line).append(System.lineSeparator());
                CommandResult result = executeOneLine(scriptContext, line);
                output.append(result.getMessage()).append(System.lineSeparator());
                if (result.isExit()) {
                    shouldExit = true;
                    break;
                }
            }

            return new CommandResult(output.toString(), shouldExit);
        } finally {
            runningScripts.remove(scriptPath);
        }
    }

    private CommandResult executeOneLine(CommandContext context, String line) throws Exception {
        String[] parts = line.trim().split("\\s+", 2);
        String commandName = parts[0];
        String arguments = parts.length > 1 ? parts[1] : "";

        Command command = context.getCommandRegistry().get(commandName);
        if (command == null) {
            return CommandResult.message("Неизвестная команда: " + commandName);
        }

        context.addToHistory(commandName);
        return command.execute(context, arguments);
    }
}