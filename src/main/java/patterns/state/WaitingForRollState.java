package patterns.state;

import logic.model.Player;
import logic.tiles.TaxTile;
import patterns.mvp.model.GameModel;
import logic.tiles.Tile;

public class WaitingForRollState implements TurnState{
    @Override
    public void roll(GameModel model) {
        Player player = model.getCurrentPlayer();
        int dice = model.rollDice();

        player.move(dice);

        StringBuilder message = new StringBuilder();
        message.append(player.getName())
                .append(" rolled ")
                .append(model.getDice1())
                .append(" + ")
                .append(model.getDice2())
                .append(" = ")
                .append(dice);

        boolean passedGo = false;

        if (player.getPosition() >= model.getBoard().getSize()) {
            player.receive(200);
            player.setPosition(player.getPosition() % model.getBoard().getSize());
            passedGo = true;
        }

        Tile tile = model.getCurrentPlayerTile();
        tile.onLand(player, model.getGame());

        message.append(" and landed on ").append(tile.getTile());

        if (passedGo) {
            message.append(". Passed GO and received $200");
        }

        if (tile instanceof TaxTile taxTile) {
            message.append(". Paid tax: $").append(taxTile.getTaxAmount());
        }

        model.setLastMessage(message.toString());

        if (model.getGame().isGameOver()) {
            model.setTurnState(new GameOverState());
            return;
        }

        if (model.canCurrentPlayerBuyCurrentProperty()) {
            model.setTurnState(new WaitingForBuyState());
        } else {
            model.setTurnState(new TurnFinishedState());
        }
    }

    @Override
    public String getName() {
        return "ROLL";
    }
}

