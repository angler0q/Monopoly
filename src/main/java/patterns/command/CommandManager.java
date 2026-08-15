package patterns.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/**
 * Manages execution of game commands and stores command history.
 */
public class CommandManager {
    private static final Logger LOGGER = Logger.getLogger(CommandManager.class.getName());

    private final List<GameCommand> history = new ArrayList<>();

    /**
     * Executes the given command and stores it in history.
     * If the command is null, execution is skipped.
     *
     * @param command command to execute
     */
    public void execute(GameCommand command) {
        if (command == null) {
            LOGGER.severe("Attempted to execute null command."); // ERROR
            return;
        }

        LOGGER.info("Executing command: " + command.getDescription()); // INFO

        LOGGER.fine("Before execution of command."); // DEBUG

        try {
            command.execute();
            history.add(command);
            LOGGER.info("Command finished: " + command.getDescription()); // INFO
        } catch (Exception e) {
            LOGGER.severe("Error while executing command: " + e.getMessage()); // ERROR
        }
    }

    /**
     * Returns an unmodifiable view of executed command history.
     *
     * @return command execution history
     */
    public List<GameCommand> getHistory() {
        return Collections.unmodifiableList(history);
    }
}