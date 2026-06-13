package command;

import model.Address;
import model.Organization;

/**
 * Фильтрует элементы по officialAddress.
 */
public class FilterLessThanOfficialAddressCommand implements Command {
    @Override
    public String name() {
        return "filter_less_than_official_address";
    }

    @Override
    public String description() {
        return "вывести элементы, officialAddress которых меньше заданного";
    }

    @Override
    public CommandResult execute(CommandContext context, String arguments) throws Exception {
        Address address = context.getInputReader().readAddressNullable();
        if (address == null) {
            return CommandResult.message("Для фильтра нужен не null officialAddress");
        }

        StringBuilder builder = new StringBuilder();
        for (Organization organization : context.getManager().filterLessThanOfficialAddress(address)) {
            builder.append(organization).append(System.lineSeparator());
        }

        return builder.length() == 0
                ? CommandResult.message("Подходящих элементов нет")
                : CommandResult.message(builder.toString());
    }
}