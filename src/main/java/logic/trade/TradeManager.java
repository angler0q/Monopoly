package logic.trade;

import logic.trade.Trade;
import logic.trade.TradeService;

public class TradeManager {

    private Trade pending;

    public void create(Trade trade) {
        if (pending != null) return; // уже есть трейд
        this.pending = trade;
    }

    public void accept() {
        if (pending == null) return;

        TradeService.execute(pending);
        pending = null;
    }

    public void decline() {
        pending = null;
    }

    public boolean hasPending() {
        return pending != null;
    }
}