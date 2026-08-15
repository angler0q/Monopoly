package patterns.state;

import logic.model.Player;
import patterns.mvp.model.GameModel;
import logic.tiles.Property;

public class WaitingForBuyState implements TurnState {

    @Override
    public void buy(GameModel model) {
        Player player = model.getCurrentPlayer();
        Property property = model.getCurrentPlayerProperty();

        if (property == null) {
            model.setTurnState(new TurnFinishedState());
            return;
        }

        player.buyProperty(property);

        model.setLastMessage(player.getName() + " bought " + property.getTile());

        model.setTurnState(new TurnFinishedState());
    }

    @Override
    public void endTurn(GameModel model) {
        model.setTurnState(new TurnFinishedState());
    }

    @Override
    public String getName() {
        return "BUY";
    }

}
