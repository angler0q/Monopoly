package patterns.mvp.model;


import java.util.ArrayList;
import java.util.List;

public class PlayerSetupModel {

    private int playerCount = 2;

    public int getPlayerCount() {
        return playerCount;
    }

    public void setPlayerCount(int playerCount) {
        if (playerCount < 2) {
            this.playerCount = 2;
        } else if (playerCount > 6) {
            this.playerCount = 6;
        } else {
            this.playerCount = playerCount;
        }
    }

    public List<String> normalizeNames(List<String> rawNames) {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < rawNames.size(); i++) {
            String name = rawNames.get(i);

            if (name == null || name.trim().isEmpty()) {
                result.add("Player " + (i + 1));
            } else {
                result.add(name.trim());
            }
        }

        return result;
    }
}
