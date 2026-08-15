package patterns.command;

import patterns.mvp.model.GameModel;

public class BuyPropertyCommand extends BaseGameCommand {

    public BuyPropertyCommand(GameModel model) {
        super(model);
    }

    @Override
    public void execute() {
        model.getTurnState().buy(model);
    }

    @Override
    public String getDescription() {
        return "Buy property";
    }
}