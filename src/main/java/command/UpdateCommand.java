package command;

import input.OrganizationDraft;
import model.Address;
import model.Organization;

/**
 * Обновляет элемент по id.
 */
public class UpdateCommand implements Command {
    @Override
    public String name() {
        return "update";
    }

    @Override
    public String description() {
        return "обновить элемент по id";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) throws Exception {

        if (arguments != null && arguments.trim().split("\\s+").length > 1) {
            return CommandResult.message("Ошибка: команда принимает только один аргумент - id");
        }

        long id = CommandArguments.parsePositiveLong(arguments, "id");

        Organization old = context.getManager().findById(id).orElse(null);
        if (old == null) {
            return CommandResult.message("Элемент с таким id не найден");
        }

        System.out.println("Текущие значения:");
        System.out.println("  name: " + old.getName());
        System.out.println("  coordinates.x: " + old.getCoordinates().getX());
        System.out.println("  coordinates.y: " + old.getCoordinates().getY());
        System.out.println("  annualTurnover: " + old.getAnnualTurnover());
        System.out.println("  type: " + (old.getType() == null ? "null" : old.getType()));

        Address addr = old.getOfficialAddress();
        if (addr == null) {
            System.out.println("  address: null");
        } else {
            System.out.println("  address.street: " + addr.getStreet());
            System.out.println("  address.zipCode: " + addr.getZipCode());
        }
        System.out.println();

        OrganizationDraft draft = context.getInputReader().readOrganizationDraft();

        boolean updated = context.getManager().update(id, draft);
        if (updated) {
            return CommandResult.message("Элемент обновлен");
        }
        return CommandResult.message("Элемент с таким id не найден");
    }
}