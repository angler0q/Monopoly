package patterns.mvp.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MenuView {

    private final BorderPane root = new BorderPane();

    private final Label titleLabel = new Label();
    private final Label subtitleLabel = new Label();

    private final Button startButton = new Button("Start Game");
    private final Button rulesButton = new Button("Rules");
    private final Button exitButton = new Button("Exit");
    private final Button loadButton = new Button("Load Game");

    public MenuView() {
        buildUI();
    }

    private void buildUI() {
        root.setBackground(new Background(
                new BackgroundFill(Color.web("#0B1F3A"), CornerRadii.EMPTY, Insets.EMPTY)
        ));

        VBox centerBox = new VBox(18);
        centerBox.setAlignment(Pos.CENTER);

        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 40));

        subtitleLabel.setTextFill(Color.web("#B9D6FF"));
        subtitleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));

        styleButton(startButton);
        styleButton(rulesButton);
        styleButton(exitButton);
        styleButton(loadButton);

        centerBox.getChildren().addAll(
                titleLabel,
                subtitleLabel,
                startButton,
                loadButton,
                rulesButton,
                exitButton
        );

        root.setCenter(centerBox);
    }

    private void styleButton(Button button) {
        button.setPrefWidth(240);
        button.setPrefHeight(50);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 16));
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

    public Scene createScene() {
        return new Scene(root, 1000, 700);
    }

    public void setTitle(String title) {
        titleLabel.setText(title);
    }

    public void setSubtitle(String subtitle) {
        subtitleLabel.setText(subtitle);
    }

    public Button getStartButton() {
        return startButton;
    }

    public Button getRulesButton() {
        return rulesButton;
    }

    public Button getExitButton() {
        return exitButton;
    }
    public Button getLoadButton() {
        return loadButton;
    }
}