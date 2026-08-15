package patterns.mvp.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import logic.model.Player;

import javax.swing.*;
import java.util.List;

public class GameView {

    private final BorderPane root = new BorderPane();

    private final GridPane boardGrid = new GridPane();

    private final Label currentPlayerLabel = new Label("Current Player: ");
    private final Label diceLabel = new Label("Dice: -");

    private final TextArea logArea = new TextArea();

    private final VBox playersContainer = new VBox(14);
    private final ScrollPane playersScroll = new ScrollPane(playersContainer);

    private final Button rollDiceButton = new Button("Roll Dice");
    private final Button buyButton = new Button("Buy Property");
    private final Button upgradeButton = new Button("Upgrade Property");
    private final Button tradeButton = new Button("Trade Property");
    private final Button backButton = new Button("Back to Menu");
    private final Button endTurnButton = new Button("End Turn");

    private final Button saveButton = new Button("Save Game");
    private final Button loadButton = new Button("Load Game");

    public GameView() {
        buildUI();
    }

    private void buildUI() {
        root.setBackground(new Background(
                new BackgroundFill(Color.web("#0B1F3A"), CornerRadii.EMPTY, Insets.EMPTY)
        ));

        currentPlayerLabel.setTextFill(Color.web("#173B6C"));
        currentPlayerLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 20));

        diceLabel.setTextFill(Color.web("#173B6C"));
        diceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        boardGrid.setHgap(4);
        boardGrid.setVgap(4);
        boardGrid.setPadding(new Insets(4, 10, 10, 10));
        boardGrid.setAlignment(Pos.TOP_LEFT);

        VBox rightPanel = new VBox(12);
        rightPanel.setPadding(new Insets(12, 16, 16, 8));
        rightPanel.setPrefWidth(320);
        rightPanel.setMinWidth(300);

        styleButton(rollDiceButton);
        styleButton(buyButton);
        styleButton(upgradeButton);
        styleButton(tradeButton);
        styleButton(backButton);
        styleButton(endTurnButton);
        styleButton(saveButton);
        styleButton(loadButton);

        playersContainer.setPadding(new Insets(4));
        playersScroll.setFitToWidth(true);
        playersScroll.setPrefViewportHeight(360);
        playersScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.setPrefHeight(230);
        logArea.setStyle("""
                -fx-control-inner-background: #E7EEF8;
                -fx-text-fill: #173052;
                -fx-font-size: 13px;
                -fx-background-radius: 12;
                -fx-border-radius: 12;
                -fx-border-color: #9CB9E2;
                -fx-border-width: 2;
                """);

        rightPanel.getChildren().addAll(
                new LabelStyled("Players"),
                playersScroll,
                new LabelStyled("Game Log"),
                logArea
        );
        VBox.setVgrow(playersScroll, Priority.ALWAYS);
        VBox.setVgrow(logArea, Priority.ALWAYS);

        root.setCenter(boardGrid);
        root.setRight(rightPanel);
    }



    private void styleButton(Button button) {
        button.setPrefWidth(220);
        button.setPrefHeight(44);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        button.setTextFill(Color.WHITE);
        button.setStyle("""
                -fx-background-color: linear-gradient(to bottom, #1E5AA8, #153E75);
                -fx-background-radius: 12;
                -fx-border-radius: 12;
                -fx-border-color: #7DB3FF;
                -fx-border-width: 2;
                -fx-cursor: hand;
                """);
    }

    public VBox createCenterControlsBox() {

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        VBox box = new VBox(12,
                currentPlayerLabel,
                diceLabel,
                rollDiceButton,
                buyButton,
                upgradeButton,
                tradeButton,
                endTurnButton,
                saveButton,
                loadButton,
                spacer,
                backButton
        );
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(18));
        box.setPrefSize(300, 300);
        box.setMaxSize(300, 340);
        box.setStyle("""
                -fx-background-color: linear-gradient(to bottom, #F8FBFF, #E3EEF9);
                -fx-background-radius: 22;
                -fx-border-radius: 22;
                -fx-border-color: #AFC7E7;
                -fx-border-width: 3;
                """);
        return box;
    }

    public void updatePlayers(List<Player> players) {
        playersContainer.getChildren().clear();

        for (Player p : players) {
            Label label = new Label(p.getName() + " | $" + p.getMoney());
            label.setTextFill(Color.WHITE);
            playersContainer.getChildren().add(label);
        }
    }

    public Scene createScene() {
        return new Scene(root, 1600, 950);
    }

    public GridPane getBoardGrid() {
        return boardGrid;
    }

    public Label getCurrentPlayerLabel() {
        return currentPlayerLabel;
    }

    public Label getDiceLabel() {
        return diceLabel;
    }

    public TextArea getLogArea() {
        return logArea;
    }

    public VBox getPlayersContainer() {
        return playersContainer;
    }

    public Button getRollDiceButton() {
        return rollDiceButton;
    }

    public Button getBuyButton() {
        return buyButton;
    }

    public Button getUpgradeButton() {
        return upgradeButton;
    }

    public Button getTradeButton() {
        return tradeButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public Button getEndTurnButton() {
        return endTurnButton;
    }

    private static class LabelStyled extends Label {
        public LabelStyled(String text) {
            super(text);
            setTextFill(Color.WHITE);
            setFont(Font.font("Arial", FontWeight.BOLD, 18));
        }
    }

    public Button getSaveButton() {
        return saveButton;
    }

    public Button getLoadButton() {
        return loadButton;
    }
    public void showMessage(String message) {
        logArea.appendText(message + "\n");
    }

}