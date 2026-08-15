package patterns.mvp.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

public class PlayerSetupView {

    private final BorderPane root = new BorderPane();

    private final Label titleLabel = new Label("PLAYER SETUP");
    private final Label countLabel = new Label("Number of players");

    private final ComboBox<Integer> playerCountBox = new ComboBox<>();

    private final VBox namesBox = new VBox(12);

    private final Button startGameButton = new Button("Start Game");
    private final Button backButton = new Button("Back");

    private final List<TextField> nameFields = new ArrayList<>();

    public PlayerSetupView() {
        buildUI();
    }

    private void buildUI() {
        root.setBackground(new Background(
                new BackgroundFill(Color.web("#0B1F3A"), CornerRadii.EMPTY, Insets.EMPTY)
        ));

        VBox mainBox = new VBox(20);
        mainBox.setAlignment(Pos.TOP_CENTER);
        mainBox.setPadding(new Insets(40));

        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 34));

        countLabel.setTextFill(Color.web("#DCEBFF"));
        countLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        playerCountBox.getItems().addAll(2, 3, 4, 5, 6);
        playerCountBox.setValue(2);
        playerCountBox.setPrefWidth(220);
        playerCountBox.setStyle("""
                -fx-background-color: White;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-background-radius: 10;
                -fx-border-color: #7DB3FF;
                -fx-border-radius: 10;
                -fx-border-width: 2;
                """);

        namesBox.setAlignment(Pos.CENTER);
        rebuildNameFields(2);

        HBox buttonsBox = new HBox(16);
        buttonsBox.setAlignment(Pos.CENTER);

        styleButton(startGameButton);
        styleButton(backButton);

        buttonsBox.getChildren().addAll(backButton, startGameButton);

        mainBox.getChildren().addAll(
                titleLabel,
                countLabel,
                playerCountBox,
                namesBox,
                buttonsBox
        );

        root.setCenter(mainBox);
    }

    private void styleButton(Button button) {
        button.setPrefWidth(180);
        button.setPrefHeight(46);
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

        button.setOnMouseEntered(e -> button.setStyle("""
                -fx-background-color: linear-gradient(to bottom, #2A6FD0, #1B4F95);
                -fx-background-radius: 12;
                -fx-border-radius: 12;
                -fx-border-color: #A8CCFF;
                -fx-border-width: 2;
                -fx-cursor: hand;
                """));

        button.setOnMouseExited(e -> button.setStyle("""
                -fx-background-color: linear-gradient(to bottom, #1E5AA8, #153E75);
                -fx-background-radius: 12;
                -fx-border-radius: 12;
                -fx-border-color: #7DB3FF;
                -fx-border-width: 2;
                -fx-cursor: hand;
                """));
    }

    public void rebuildNameFields(int count) {
        nameFields.clear();
        namesBox.getChildren().clear();

        for (int i = 1; i <= count; i++) {
            VBox fieldBox = new VBox(6);
            fieldBox.setAlignment(Pos.CENTER_LEFT);
            fieldBox.setMaxWidth(320);

            Label label = new Label("Player " + i + " nickname");
            label.setTextFill(Color.web("#DCEBFF"));
            label.setFont(Font.font("Arial", FontWeight.BOLD, 14));

            TextField textField = new TextField();
            textField.setPromptText("Enter nickname");
            textField.setPrefWidth(320);
            textField.setStyle("""
                    -fx-background-color: #EAF3FF;
                    -fx-text-fill: #0B1F3A;
                    -fx-prompt-text-fill: #5A6E8A;
                    -fx-background-radius: 10;
                    -fx-border-color: #7DB3FF;
                    -fx-border-radius: 10;
                    -fx-border-width: 2;
                    -fx-font-size: 14px;
                    """);

            nameFields.add(textField);
            fieldBox.getChildren().addAll(label, textField);
            namesBox.getChildren().add(fieldBox);
        }
    }

    public Scene createScene() {
        return new Scene(root, 1000, 700);
    }

    public ComboBox<Integer> getPlayerCountBox() {
        return playerCountBox;
    }

    public Button getStartGameButton() {
        return startGameButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public List<String> getPlayerNames() {
        List<String> names = new ArrayList<>();
        for (TextField field : nameFields) {
            names.add(field.getText());
        }
        return names;
    }
}