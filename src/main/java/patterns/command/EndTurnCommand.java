package patterns.command;

import patterns.mvp.model.GameModel;

public class EndTurnCommand extends BaseGameCommand{

    public EndTurnCommand(GameModel model) {
        super(model);
    }

    @Override
    public void execute() {
        model.getTurnState().endTurn(model);
    }

    @Override
    public String getDescription() {
        return "End turn";
    }
}
