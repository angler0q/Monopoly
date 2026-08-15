package patterns.command;

import patterns.mvp.model.GameModel;

public class RollDiceCommand extends BaseGameCommand {

    public RollDiceCommand(GameModel model) {
        super(model);
    }

    @Override
    public void execute() {
        model.getTurnState().roll(model);
    }

    @Override
    public String getDescription() {
        return "Roll dice";
    }
}