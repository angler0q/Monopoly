package patterns.mvp.presenter;

import logic.model.Player;
import logic.tiles.Property;
import logic.trade.*;
import patterns.mvp.view.TradeView;

public class TradePresenter {

    private final TradeView view;
    private final TradeManager manager;

    private Player from;
    private Player to;

    public TradePresenter(TradeView view, TradeManager manager) {
        this.view = view;
        this.manager = manager;
    }

    public void init(Player from, Player to) {
        this.from = from;
        this.to = to;

        view.setMyProperties(from.getOwnedProperties());
        view.setOtherProperties(to.getOwnedProperties());
    }

    public void onCreateTrade(int typeIndex, Property my, Property other, String moneyText) {

        if (manager.hasPending()) {
            view.showMessage("Already waiting for response");
            return;
        }

        TradeType type = typeIndex == 0
                ? TradeType.TILE_FOR_TILE
                : TradeType.MONEY_FOR_TILE;

        Trade t = new Trade(from, to, type);

        if (type == TradeType.TILE_FOR_TILE) {
            if (my == null || other == null) return;

            t.setTileFrom(my);
            t.setTileTo(other);

            view.showMessage("Swap offer created");

        } else {
            int money;
            try {
                money = Integer.parseInt(moneyText);
            } catch (Exception e) {
                view.showMessage("Invalid money");
                return;
            }

            if (other == null) return;

            t.setTileTo(other);
            t.setMoney(money);

            view.showMessage("Money offer created");
        }

        manager.create(t);
        view.showMessage("Waiting for response...");
    }

    public void onAccept() {
        if (!manager.hasPending()) {
            view.showMessage("No trade to accept");
            return;
        }

        manager.accept();
        view.showMessage("Trade accepted");
        refresh();
    }

    public void onDecline() {
        if (!manager.hasPending()) {
            view.showMessage("No trade to decline");
            return;
        }

        manager.decline();
        view.showMessage("Trade declined");
    }

    private void refresh() {
        view.setMyProperties(from.getOwnedProperties());
        view.setOtherProperties(to.getOwnedProperties());
    }
}