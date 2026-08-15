package patterns.mvp.model;

import logic.model.Board;
import logic.model.Game;
import logic.model.Player;
import patterns.observer.GameObserver;
import patterns.state.TurnState;
import patterns.state.WaitingForRollState;
import logic.tiles.Property;
import logic.tiles.Tile;

import java.util.ArrayList;
import java.util.List;

public class GameModel {
    private Game game;
    private final List<GameObserver> observers = new ArrayList<>();

    private int lastDice = 0;
    private String lastMessage = "Game started.";

    private TurnState turnState = new WaitingForRollState();

    public GameModel(Game game) {
        this.game = game;
    }

    public void setGame(Game game) {
        this.game = game;
        notifyObservers();
    }

    public GameModel(List<String> playerNames) {
        this.game = new Game(playerNames);
    }

    public Game getGame() {
        return game;
    }

    public int getLastDice() {
        return lastDice;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
        notifyObservers();
    }

    public Player getCurrentPlayer() {
        return game.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return game.getPlayers();
    }

    public Board<Tile> getBoard() {
        return game.getBoard();
    }

    public TurnState getTurnState() {
        return turnState;
    }

    public void setTurnState(TurnState turnState) {
        this.turnState = turnState;
        notifyObservers();
    }

    public int rollDice() {
        game.getDice().roll();
        lastDice = game.getDice().getTotal();
        notifyObservers();
        return lastDice;
    }

    public int getDice1() {
        return game.getDice().getDice1();
    }

    public int getDice2() {
        return game.getDice().getDice2();
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (GameObserver observer : observers) {
            observer.onGameChanged();
        }
    }

    public Player getPreviousPlayer() {
        int previousIndex = game.getCurrentPlayerIndex() - 1;

        if (previousIndex < 0) {
            previousIndex = game.getPlayers().size() - 1;
        }

        return game.getPlayers().get(previousIndex);
    }

    public Property getCurrentPropertyOfPreviousPlayer() {
        Player player = getPreviousPlayer();
        Tile tile = getBoard().getTile(player.getPosition());

        if (tile instanceof Property property) {
            return property;
        }

        return null;
    }

    public Tile getCurrentPlayerTile() {
        return getBoard().getTile(getCurrentPlayer().getPosition());
    }

    public Property getCurrentPlayerProperty() {
        Tile tile = getCurrentPlayerTile();
        return (tile instanceof Property p) ? p : null;
    }

    public boolean canCurrentPlayerBuyCurrentProperty() {
        Property p = getCurrentPlayerProperty();
        Player player = getCurrentPlayer();

        return p != null && !p.isOwned() && player.getMoney() >= p.getPrice();
    }

}