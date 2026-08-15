package patterns.mvp.presenter;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import patterns.mvp.model.GameModel;
import patterns.mvp.model.MenuModel;
import patterns.mvp.model.PlayerSetupModel;
import patterns.mvp.view.GameView;
import patterns.mvp.view.MenuView;
import patterns.mvp.view.PlayerSetupView;
import logic.service.SaveGameService;

import java.io.File;


public class MenuPresenter {
    private final SaveGameService saveGameService = new SaveGameService();
    private final MenuModel model;
    private final MenuView view;
    private final Stage stage;

    public MenuPresenter(MenuModel model, MenuView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.stage = stage;

        initView();
        bindActions();
    }

    private void initView() {
        view.setTitle(model.getTitle());
        view.setSubtitle(model.getSubtitle());
    }

    private void bindActions() {
        view.getStartButton().setOnAction(e -> openPlayerSetup());
        view.getRulesButton().setOnAction(e -> showRules());
        view.getExitButton().setOnAction(e -> exitApplication());
        view.getLoadButton().setOnAction(e -> loadSavedGame());
    }

    private void openPlayerSetup() {
        PlayerSetupModel setupModel = new PlayerSetupModel();
        PlayerSetupView setupView = new PlayerSetupView();
        new PlayerSetupPresenter(setupModel, setupView, stage);

        stage.setTitle("Player Setup");
        stage.setScene(setupView.createScene());
        stage.show();
    }

    private void showRules() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Rules");
        alert.setHeaderText("Game Rules");
        alert.setContentText(
                "1. Players roll the dice in turns.\n" +
                        "2. If a player lands on an unowned property, they can buy it.\n" +
                        "3. If a player lands on their own property, it is upgraded.\n" +
                        "4. After 4 stars, the property turns into 1 special star.\n" +
                        "5. If a player lands on another player's property, they must pay rent."
        );
        alert.showAndWait();
    }
    private void loadSavedGame() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load Game");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Save Files", "*.dat")
        );

        File file = fileChooser.showOpenDialog(stage);

        if (file == null) {
            return;
        }

        try {
            GameModel gameModel = new GameModel(saveGameService.load(file));
            GameView gameView = new GameView();
            new GamePresenter(gameModel, gameView, stage);

            stage.setTitle("Monopoly Board");
            stage.setScene(gameView.createScene());
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Load Error");
            alert.setHeaderText("Failed to load game");
            alert.setContentText("The selected file could not be loaded.");
            alert.showAndWait();
        }
    }


    private void exitApplication() {
        Platform.exit();
    }
}