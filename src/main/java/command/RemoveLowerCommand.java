package command;

import input.OrganizationDraft;

/**
 * Удаляет элементы, меньшие заданного.
 */
public class RemoveLowerCommand implements Command {
    @Override
    public String name() {
        return "remove_lower";
    }

    @Override
    public String description() {
        return "удалить элементы, меньшие заданного";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) throws Exception {
        OrganizationDraft draft = context.getInputReader().readOrganizationDraft();
        int removed = context.getManager().removeLower(draft);
        return CommandResult.message("Удалено элементов: " + removed);
    }
}
