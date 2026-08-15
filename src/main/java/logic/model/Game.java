package logic.model;

import logic.factory.BoardFactory;
import logic.tiles.Tile;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Represents the main game state and controls the flow of turns.
 * The game stores players, board, dice, bank, and game status.
 */
public class Game implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Player> players;
    private Board<Tile> board;
    private Dice dice;
    private Bank bank;
    private int currentPlayerIndex;
    private boolean gameOver;

    /**
     * Creates a game using an existing list of players and a prepared board.
     *
     * @param players list of players participating in the game
     * @param board board used for the game
     */
    public Game(List<Player> players, Board board) {
        this.players = players;
        this.board = board;
        this.dice = new Dice();
        this.bank = new Bank();
        this.currentPlayerIndex = 0;
        this.gameOver = false;
    }

    /**
     * Creates a new game from player names.
     * Each player starts with 1500 money on the starting tile.
     * A classic board is created automatically.
     *
     * @param playerNames list of player names
     */

    private static final String[] PLAYER_COLORS = {
            "#E74C3C", // red
            "#3498DB", // blue
            "#2ECC71", // green
            "#F1C40F", // yellow
            "#9B59B6", // purple
            "#E67E22"  // orange
    };

    public Game(List<String> playerNames) {
        this.players = new ArrayList<>();

        for (int i = 0; i < playerNames.size(); i++) {
            String name = playerNames.get(i);
            String color = PLAYER_COLORS[i % PLAYER_COLORS.length];
            this.players.add(new Player(name, 1500, 0, color));
        }

        this.board = BoardFactory.createClassicBoard();
        this.dice = new Dice();
        this.bank = new Bank();
        this.currentPlayerIndex = 0;
        this.gameOver = false;
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Board<Tile> getBoard() {
        return board;
    }

    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Starts the game loop and keeps playing turns until the game is over.
     */
    public void startGame() {
        while (!gameOver) {
            playTurn();
        }
    }

    /**
     * Executes one full turn for the current player.
     * The player rolls the dice, moves on the board, receives money for passing GO,
     * triggers the landed tile action, and then the game checks whether it should end.
     */
    public void playTurn() {
        Player player = getCurrentPlayer();

        dice.roll();
        int steps = dice.getTotal();
        player.move(steps);

        if (player.getPosition() >= board.getSize()) {
            player.receive(200);
            player.setPosition(player.getPosition() % board.getSize());
        }

        Tile tile = board.getTile(player.getPosition());
        tile.onLand(player, this);

        checkGameOver();
        if (!gameOver) {
            nextTurn();
        }
    }

    public Dice getDice() {
        return dice;
    }

    /**
     * Checks whether the game should end.
     * The game is over when one or zero non-bankrupt players remain.
     */
    public void checkGameOver() {
        int activePlayers = countPlayers(p -> !p.isBankrupt());

        if (activePlayers <= 1) {
            gameOver = true;
        }
    }

    public int countPlayers(Predicate<Player> condition) {
        int count = 0;

        for (Player player : players) {
            if (condition.test(player)) {
                count++;
            }
        }

        return count;
    }

    /**
     * Switches the turn to the next player in the list.
     */
    public void nextTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
}