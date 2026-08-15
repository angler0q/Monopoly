package patterns.command;

public interface GameCommand {
    void execute();
    String getDescription();
}
