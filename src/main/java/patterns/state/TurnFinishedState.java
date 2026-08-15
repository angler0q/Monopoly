package patterns.state;

import patterns.mvp.model.GameModel;

public class TurnFinishedState implements TurnState{

    @Override
    public void endTurn(GameModel model) {
        model.getGame().nextTurn();
        model.setTurnState(new WaitingForRollState());
    }

    @Override
    public String getName() {
        return "END";
    }

}
