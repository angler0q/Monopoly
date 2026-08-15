package patterns.command;

import logic.exeptions.InvalidGameActionException;
import logic.model.Player;
import logic.tiles.Property;
import patterns.mvp.model.GameModel;

public class TradePropertyCommand extends BaseGameCommand {
    private final Player fromPlayer;
    private final Player toPlayer;
    private final Property property;

    public TradePropertyCommand(
            GameModel model,
            Player fromPlayer,
            Player toPlayer,
            Property property
    ) {
        super(model);
        this.fromPlayer = fromPlayer;
        this.toPlayer = toPlayer;
        this.property = property;
    }

    @Override
    public void execute() {
        try {
            if (fromPlayer == null || toPlayer == null || property == null) {
                throw new InvalidGameActionException("Trade data is incomplete.");
            }

            if (fromPlayer == toPlayer) {
                throw new InvalidGameActionException("Choose different players for trade.");
            }

            if (property.getOwner() != fromPlayer) {
                throw new InvalidGameActionException("The selected player does not own this property.");
            }

            fromPlayer.removeProperty(property);
            toPlayer.getOwnedProperties().add(property);
            property.setOwner(toPlayer);

            setMessage(fromPlayer.getName() + " traded " + property.getTile() + " to " + toPlayer.getName() + ".");

        } catch (InvalidGameActionException e) {
            setMessage(e.getMessage());
        }
    }


    @Override
    public String getDescription() {
        return "Trade property";
    }
}