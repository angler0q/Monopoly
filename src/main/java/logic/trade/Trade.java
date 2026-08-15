package logic.trade;

import logic.model.Player;
import logic.tiles.Tile;

public class Trade {

    private Player from;
    private Player to;
    private TradeType type;

    private Tile tileFrom;
    private Tile tileTo;

    private int money;

    public Trade(Player from, Player to, TradeType type) {
        this.from = from;
        this.to = to;
        this.type = type;
    }

    public Player getFrom() { return from; }
    public Player getTo() { return to; }
    public TradeType getType() { return type; }

    public Tile getTileFrom() { return tileFrom; }
    public void setTileFrom(Tile tileFrom) { this.tileFrom = tileFrom; }

    public Tile getTileTo() { return tileTo; }
    public void setTileTo(Tile tileTo) { this.tileTo = tileTo; }

    public int getMoney() { return money; }
    public void setMoney(int money) { this.money = money; }
}