## Диаграмма классов

```mermaid
classDiagram
    class Organization {
        -long id
        -String name
        -Coordinates coordinates
        -LocalDate creationDate
        -Long annualTurnover
        -OrganizationType type
        -Address officialAddress
        +Organization(id, name, coordinates, creationDate, annualTurnover, type, officialAddress)
        +createGenerated() Organization
        +restore() Organization
        +withUpdatedData() Organization
        +getId() long
        +getName() String
        +getCoordinates() Coordinates
        +getCreationDate() LocalDate
        +getAnnualTurnover() Long
        +getType() OrganizationType
        +getOfficialAddress() Address
        +compareTo(Organization) int
        +equals(Object) boolean
        +hashCode() int
        +toString() String
    }

    class Coordinates {
        -Integer x
        -float y
        +Coordinates(x, y)
        +getX() Integer
        +getY() float
        +toString() String
    }

    class Address {
        -String street
        -String zipCode
        +Address(street, zipCode)
        +getStreet() String
        +getZipCode() String
        +compareTo(Address) int
        +toString() String
    }

    class OrganizationType {
        <<enum>>
        PUBLIC
        GOVERNMENT
        PRIVATE_LIMITED_COMPANY
    }

    class OrganizationDraft {
        -String name
        -Coordinates coordinates
        -Long annualTurnover
        -OrganizationType type
        -Address officialAddress
        +OrganizationDraft(name, coordinates, annualTurnover, type, officialAddress)
        +getName() String
        +getCoordinates() Coordinates
        +getAnnualTurnover() Long
        +getType() OrganizationType
        +getOfficialAddress() Address
    }

    class CollectionManager {
        -HashSet~Organization~ organizations
        -LocalDateTime initializationDate
        +CollectionManager(loadedOrganizations)
        +getCollection() Collection~Organization~
        +info() String
        +add(draft) Organization
        +update(id, draft) boolean
        +removeById(id) boolean
        +clear() void
        +addIfMin(draft) boolean
        +removeLower(draft) int
        +filterLessThanOfficialAddress(address) List~Organization~
        +ascending() List~Organization~
        +descending() List~Organization~
        +findById(id) Optional~Organization~
    }

    class InputReader {
        -BufferedReader reader
        -boolean interactive
        +InputReader()
        +InputReader(reader, interactive)
        +readLine() String
        +readNotEmptyString(fieldName) String
        +readNullableString(fieldName) String
        +readLongGreaterThanZero(fieldName) Long
        +readIntegerMax(fieldName, max) Integer
        +readFloatGreaterThan(fieldName, min) float
        +readOrganizationTypeNullable() OrganizationType
        +readCoordinates() Coordinates
        +readAddressNullable() Address
        +readOrganizationDraft() OrganizationDraft
    }

    class CsvStorage {
        -static final String HEADER
        +load(path) Set~Organization~
        +save(organizations, path) void
    }

    class CsvUtil {
        -CsvUtil()
        +splitLine(line) List~String~
        +joinLine(values) String
    }

    class ConsoleApp {
        -CollectionManager manager
        -CsvStorage storage
        -Path filePath
        -CommandRegistry commandRegistry
        +ConsoleApp(manager, storage, filePath, commandRegistry)
        +runInteractive() void
    }

    class Main {
        +main(args) void
    }

    class Command {
        <<interface>>
        +name() String
        +description() String
        +execute(context, arguments) CommandResult
    }

    class CommandContext {
        -CollectionManager manager
        -CsvStorage storage
        -Path filePath
        -InputReader inputReader
        -CommandRegistry commandRegistry
        -Deque~String~ history
        +CommandContext(manager, storage, filePath, inputReader, commandRegistry, history)
        +getManager() CollectionManager
        +getStorage() CsvStorage
        +getFilePath() Path
        +getInputReader() InputReader
        +getCommandRegistry() CommandRegistry
        +getHistory() Deque~String~
        +addToHistory(commandName) void
    }

    class CommandRegistry {
        -Map~String, Command~ commands
        +register(command) void
        +get(name) Command
        +all() Collection~Command~
    }

    class CommandResult {
        -String message
        -boolean exit
        +CommandResult(message, exit)
        +static message(message) CommandResult
        +static exit(message) CommandResult
        +getMessage() String
        +isExit() boolean
    }

    class CommandArguments {
        -CommandArguments()
        +static parsePositiveLong(text, argumentName) long
    }

    class AddCommand
    class AddIfMinCommand
    class ClearCommand
    class ExecuteScriptCommand
    class ExitCommand
    class FilterLessThanOfficialAddressCommand
    class HelpCommand
    class HistoryCommand
    class InfoCommand
    class PrintAscendingCommand
    class PrintDescendingCommand
    class RemoveByIdCommand
    class RemoveLowerCommand
    class SaveCommand
    class ShowCommand
    class UpdateCommand

    %% Наследование команд
    Command <|.. AddCommand
    Command <|.. AddIfMinCommand
    Command <|.. ClearCommand
    Command <|.. ExecuteScriptCommand
    Command <|.. ExitCommand
    Command <|.. FilterLessThanOfficialAddressCommand
    Command <|.. HelpCommand
    Command <|.. HistoryCommand
    Command <|.. InfoCommand
    Command <|.. PrintAscendingCommand
    Command <|.. PrintDescendingCommand
    Command <|.. RemoveByIdCommand
    Command <|.. RemoveLowerCommand
    Command <|.. SaveCommand
    Command <|.. ShowCommand
    Command <|.. UpdateCommand

    %% Зависимости и композиция
    Main --> ConsoleApp
    Main --> CollectionManager
    Main --> CsvStorage
    Main --> CommandRegistry
    
    ConsoleApp --> CommandRegistry
    ConsoleApp --> CommandContext
    ConsoleApp --> CommandResult
    
    CommandContext --> CollectionManager
    CommandContext --> CsvStorage
    CommandContext --> InputReader
    CommandContext --> CommandRegistry
    
    CollectionManager --> Organization
    CollectionManager --> OrganizationDraft
    CollectionManager --> Address
    
    Organization --> Coordinates
    Organization --> Address
    Organization --> OrganizationType
    
    OrganizationDraft --> Coordinates
    OrganizationDraft --> Address
    OrganizationDraft --> OrganizationType
    
    InputReader --> Coordinates
    InputReader --> Address
    InputReader --> OrganizationType
    InputReader --> OrganizationDraft
    
    CsvStorage --> Organization
    CsvStorage --> CsvUtil
    
    ExecuteScriptCommand --> CommandContext
    UpdateCommand --> CommandArguments
    RemoveByIdCommand --> CommandArguments
    
    CommandArguments --> CommandResult
```