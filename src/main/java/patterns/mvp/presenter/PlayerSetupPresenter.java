package patterns.mvp.presenter;

import javafx.stage.Stage;
import patterns.mvp.model.GameModel;
import patterns.mvp.model.MenuModel;
import patterns.mvp.model.PlayerSetupModel;
import patterns.mvp.view.GameView;
import patterns.mvp.view.MenuView;
import patterns.mvp.view.PlayerSetupView;

import java.util.List;

public class PlayerSetupPresenter {

    private final PlayerSetupModel model;
    private final PlayerSetupView view;
    private final Stage stage;

    public PlayerSetupPresenter(PlayerSetupModel model, PlayerSetupView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.stage = stage;

        bindActions();
    }

    private void bindActions() {
        view.getPlayerCountBox().setOnAction(e -> {
            Integer selected = view.getPlayerCountBox().getValue();
            if (selected != null) {
                model.setPlayerCount(selected);
                view.rebuildNameFields(model.getPlayerCount());
            }
        });

        view.getBackButton().setOnAction(e -> goBackToMenu());
        view.getStartGameButton().setOnAction(e -> startGame());
    }

    private void goBackToMenu() {
        MenuModel menuModel = new MenuModel();
        MenuView menuView = new MenuView();
        new MenuPresenter(menuModel, menuView, stage);

        stage.setTitle("Monopoly");
        stage.setScene(menuView.createScene());
        stage.show();
    }

    private void startGame() {
        List<String> names = model.normalizeNames(view.getPlayerNames());

        GameModel gameModel = new GameModel(names);
        GameView gameView = new GameView();
        new GamePresenter(gameModel, gameView, stage);

        stage.setTitle("Monopoly Board");
        stage.setScene(gameView.createScene());
        stage.show();
    }
}