package command;

import input.OrganizationDraft;

/**
 * Добавляет элемент, если он меньше минимального.
 */
public class AddIfMinCommand implements Command {
    @Override
    public String name() {
        return "add_if_min";
    }

    @Override
    public String description() {
        return "добавить элемент, если он меньше минимального";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) throws Exception {
        OrganizationDraft draft = context.getInputReader().readOrganizationDraft();

        if (context.getManager().addIfMin(draft)) {
            return CommandResult.message("Элемент добавлен");
        }
        return CommandResult.message("Элемент не меньше минимального");
    }
}