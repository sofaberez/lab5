package command;

import input.OrganizationDraft;
import model.Organization;

/**
 * Добавляет новый элемент в коллекцию.
 */
public class AddCommand implements Command {
    @Override
    public String name() {
        return "add";
    }

    @Override
    public String description() {
        return "добавить новый элемент в коллекцию";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) throws Exception {
        OrganizationDraft draft = context.getInputReader().readOrganizationDraft();
        Organization organization = context.getManager().add(draft);
        return CommandResult.message("Элемент добавлен, id = " + organization.getId());
    }
}
