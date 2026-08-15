package patterns.command;

import logic.exeptions.InvalidGameActionException;
import logic.exeptions.NotEnoughMoneyException;
import logic.model.Player;
import logic.tiles.Property;
import patterns.mvp.model.GameModel;

public class UpgradePropertyCommand extends BaseGameCommand {

    public UpgradePropertyCommand(GameModel model) {
        super(model);
    }
    @Override
    public void execute() {
        try {
            Property property = model.getCurrentPlayerProperty();
            Player player = model.getCurrentPlayer();

            if (property == null) {
                throw new InvalidGameActionException("This tile is not a property.");
            }

            if (property.getOwner() != player) {
                throw new InvalidGameActionException("You can only upgrade your own property.");
            }

            if (property.isMaxUpgradeReached() || property.hasSpecialStar()) {
                throw new InvalidGameActionException(property.getTile() + " already has the maximum upgrade.");
            }

            if (player.getMoney() < property.getUpgradeCost()) {
                throw new NotEnoughMoneyException(
                        player.getName() + " does not have enough money to upgrade " + property.getTile() + "."
                );
            }

            boolean upgraded = property.upgrade(player);

            if (upgraded) {
                setMessage(player.getName() + " upgraded " + property.getTile() + ".");
            } else {
                setMessage("Upgrade failed.");
            }

        } catch (InvalidGameActionException | NotEnoughMoneyException e) {
            setMessage(e.getMessage());
        }
    }


    @Override
    public String getDescription() {
        return "Upgrade property";
    }
}