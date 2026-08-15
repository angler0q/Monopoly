package patterns.state;

public class GameOverState implements TurnState{

    @Override
    public String getName() {
        return "GAME_OVER";
    }

}
