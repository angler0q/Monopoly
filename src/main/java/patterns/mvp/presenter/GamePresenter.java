package patterns.mvp.presenter;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import logic.model.Player;
import logic.trade.TradeManager;
import patterns.command.*;
import patterns.mvp.model.GameModel;
import patterns.mvp.model.MenuModel;
import patterns.mvp.model.TradeDialog;
import patterns.mvp.view.GameView;
import patterns.mvp.view.MenuView;
import patterns.observer.GameObserver;
import logic.service.SaveGameService;
import patterns.state.TurnFinishedState;
import patterns.state.WaitingForBuyState;
import logic.tiles.Property;
import logic.tiles.Tile;

import java.io.File;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javafx.scene.shape.Circle;
import javafx.scene.layout.HBox;

public class GamePresenter implements GameObserver {
    private final GameModel model;
    private final GameView view;
    private final Stage stage;
    private String lastLogMessage = "";
    private final SaveGameService saveGameService = new SaveGameService();

    private final CommandManager commandManager = new CommandManager();

    private final TradeManager tradeManager = new TradeManager();

    public GamePresenter(GameModel model, GameView view, Stage stage) {
        this.model = model;
        this.view = view;
        this.stage = stage;
        model.addObserver(this);

        bindActions();
        refreshAll();
    }

    private void executeCommand(GameCommand command) {
        commandManager.execute(command);

        String message = model.getLastMessage();
        if (message != null && !message.equals(lastLogMessage)) {
            addLog(message);
            lastLogMessage = message;
        }
    }

    private void bindActions() {
        view.getRollDiceButton().setOnAction(e -> {
            executeCommand(new RollDiceCommand(model));
            offerBuyIfNeeded();
        });

        view.getBuyButton().setOnAction(e -> {
            executeCommand(new BuyPropertyCommand(model));
        });

        view.getUpgradeButton().setOnAction(e -> {
            executeCommand(new UpgradePropertyCommand(model));
        });

        view.getTradeButton().setOnAction(e -> onTradeRequest());

        view.getBackButton().setOnAction(e -> goBackToMenu());
        view.getEndTurnButton().setOnAction(e -> {
            executeCommand(new EndTurnCommand(model));
        });

        view.getSaveButton().setOnAction(e -> saveGame());
        view.getLoadButton().setOnAction(e -> loadGame());
    }

    private void refreshAll() {
        refreshLabels();
        refreshPlayers();
        refreshBoard();
        refreshButtons();
    }

    public void onTradeRequest() {

        Player current = model.getCurrentPlayer();

        Player other = model.getPlayers().stream()
                .filter(p -> p != current)
                .findFirst()
                .orElse(null);

        if (other == null) {
            view.showMessage("No player to trade with");
            return;
        }

        TradeDialog dialog = new TradeDialog(current, other, tradeManager);

        dialog.setOnClose(() -> refreshGame());

        dialog.show();
    }

    private void refreshGame() {
        refreshAll();
    }


    private void refreshButtons() {
        view.getEndTurnButton().setDisable(!(model.getTurnState() instanceof TurnFinishedState));
    }

    private void refreshLabels() {
        view.getCurrentPlayerLabel().setText("Current Player: " + model.getCurrentPlayer().getName());
        view.getDiceLabel().setText("Dice Roll: " + model.getDice1() + " + " + model.getDice2() + " = " + model.getLastDice());
    }

    private Label createCardTitleLabel(String text, int size) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, size));
        label.setTextFill(Color.BLACK);
        label.setStyle("-fx-text-fill: #1F1F1F;");
        return label;
    }

    private void refreshPlayers() {
        view.getPlayersContainer().getChildren().clear();

        for (Player player : model.getPlayers()) {
            String owned = player.getOwnedProperties().isEmpty()
                    ? "None"
                    : player.getOwnedProperties().stream()
                    .map(Property::getTile)
                    .collect(Collectors.joining(", "));

            Label nameLabel = new Label(player.getName());
            nameLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 18));
            nameLabel.setTextFill(Color.BLACK);
            nameLabel.setStyle("-fx-text-fill: #1F1F1F;");

            Circle playerDot = new Circle(6);
            playerDot.setFill(Color.web(player.getColor()));
            playerDot.setStroke(Color.WHITE);
            playerDot.setStrokeWidth(1.5);

            HBox playerHeader = new HBox(8, playerDot, nameLabel);
            playerHeader.setAlignment(Pos.CENTER_LEFT);

            Label moneyLabel = createPlayerInfoLabel("Money: $" + player.getMoney());
            Label positionLabel = createPlayerInfoLabel("Current tile: " + model.getBoard().getTile(player.getPosition()).getTile());
            Label indexLabel = createPlayerInfoLabel("Tile index: " + player.getPosition());

            Label propertyTitle = new Label("Owned properties:");
            propertyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            propertyTitle.setTextFill(Color.BLACK);
            propertyTitle.setStyle("-fx-text-fill: #1F1F1F;");

            Label propertiesLabel = createPlayerInfoLabel(owned);
            propertiesLabel.setWrapText(true);
            propertiesLabel.setMaxWidth(270);

            VBox card = new VBox(8, playerHeader, moneyLabel, positionLabel, indexLabel, propertyTitle, propertiesLabel);
            card.setPadding(new Insets(16));
            card.setStyle("""
        -fx-background-color: linear-gradient(to bottom, #F7FAFF, #EAEFF7);
        -fx-background-radius: 16;
        -fx-border-radius: 16;
        -fx-border-color: #AFC7E7;
        -fx-border-width: 2;
        """);

            if (player == model.getCurrentPlayer()) {
                card.setStyle(card.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(125,179,255,0.45), 16, 0.2, 0, 0);");
            }

            view.getPlayersContainer().getChildren().add(card);
        }
    }

    private Label createPlayerInfoLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 13));
        label.setTextFill(Color.web("#0F2C4F"));
        label.setStyle("-fx-text-fill: #0F2C4F;");
        return label;
    }

    private void refreshBoard() {
        GridPane boardGrid = view.getBoardGrid();
        boardGrid.getChildren().clear();

        List<Tile> tiles = model.getBoard().getTiles();
        int[][] positions = createBoardPositions();

        for (int i = 0; i < tiles.size() && i < positions.length; i++) {
            Tile tile = tiles.get(i);
            int row = positions[i][0];
            int col = positions[i][1];

            Label label = new Label(buildTileText(tile, i));
            label.setWrapText(true);
            label.setAlignment(Pos.TOP_CENTER);
            label.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
            label.setFont(Font.font("Arial", FontWeight.BOLD, 11));
            label.setTextFill(Color.web("#173052"));
            label.setPadding(new Insets(8));

            boolean corner = isCorner(row, col);
            double width = corner ? 100 : (row == 0 || row == 10 ? 85 : 85);
            double height = corner ? 100 : (row == 0 || row == 10 ? 85 : 85);
            label.setPrefSize(width, height);
            label.setMinSize(width, height);
            label.setMaxSize(width, height);
            label.setStyle(tileStyle(tile, corner));

            HBox tokens = createPlayerTokens(i);

            StackPane cell = new StackPane(label, tokens);
            StackPane.setAlignment(label, Pos.CENTER);
            StackPane.setAlignment(tokens, Pos.BOTTOM_CENTER);

            cell.setAlignment(Pos.CENTER);
            boardGrid.add(cell, col, row);
        }

        VBox controlsBox = view.createCenterControlsBox();
        boardGrid.add(controlsBox, 3, 3, 5, 5);
        GridPane.setHgrow(controlsBox, Priority.ALWAYS);
        GridPane.setVgrow(controlsBox, Priority.ALWAYS);
        GridPane.setValignment(controlsBox, javafx.geometry.VPos.TOP);
        controlsBox.setTranslateY(-35);
    }

    private String buildTileText(Tile tile, int tileIndex) {
        StringBuilder text = new StringBuilder(tile.getTile());

        if (tile instanceof Property property) {
            text.append("\nPrice: $").append(property.getPrice());

            if (property.isOwned()) {
                text.append("\nOwner: ").append(property.getOwner().getName());
            }

            text.append("\nStars: ").append(property.getUpgradeLabel());
        }

        return text.toString();
    }

    private String tileStyle(Tile tile, boolean corner) {
        String background;

        if (tile instanceof Property property) {
            if (property.isOwned()) {
                background = property.getOwner().getColor();
            } else {
                background = "#FFFFFF";
            }
        } else {
            background = switch (tile.getClass().getSimpleName()) {
                case "GoTile", "JailTile", "GoToJailTile", "FreeParkingTile" -> "#F3DE9B";
                case "ChanceTile" -> "#F7E2EC";
                case "CommunityChestTile" -> "#DCE8F8";
                case "TaxTile" -> "#F0E1BF";
                default -> "#FFFFFF";
            };
        }

        String borderWidth = corner ? "2.6" : "2";

        return """
            -fx-background-color: %s;
            -fx-border-color: #0F2C4F;
            -fx-border-width: %s;
            -fx-background-radius: 4;
            -fx-border-radius: 4;
            """.formatted(background, borderWidth);
    }

    private HBox createPlayerTokens(int tileIndex) {
        HBox box = new HBox(4);
        box.setAlignment(Pos.BOTTOM_CENTER);

        for (Player player : model.getPlayers()) {
            if (player.getPosition() == tileIndex) {
                Circle token = new Circle(6);
                token.setFill(Color.web(player.getColor()));
                token.setStroke(Color.WHITE);
                token.setStrokeWidth(1.5);
                box.getChildren().add(token);
            }
        }

        return box;
    }

    private boolean isCorner(int row, int col) {
        return (row == 0 || row == 10) && (col == 0 || col == 10);
    }

    private int[][] createBoardPositions() {
        int[][] positions = new int[40][2];
        int index = 0;

        for (int col = 0; col <= 10; col++) {
            positions[index++] = new int[]{0, col};
        }

        for (int row = 1; row <= 9; row++) {
            positions[index++] = new int[]{row, 10};
        }

        for (int col = 10; col >= 0; col--) {
            positions[index++] = new int[]{10, col};
        }

        for (int row = 9; row >= 1; row--) {
            positions[index++] = new int[]{row, 0};
        }

        return positions;
    }

    private void openTradeDialog() {
        ChoiceDialog<Player> fromDialog = new ChoiceDialog<>();
        fromDialog.getItems().addAll(model.getPlayers());
        fromDialog.setTitle("Trade Property");
        fromDialog.setHeaderText("Select the owner of the property");
        fromDialog.setContentText("From player:");

        Optional<Player> fromResult = fromDialog.showAndWait();
        if (fromResult.isEmpty()) return;

        Player fromPlayer = fromResult.get();

        ChoiceDialog<Player> toDialog = new ChoiceDialog<>();
        toDialog.getItems().addAll(model.getPlayers());
        toDialog.setTitle("Trade Property");
        toDialog.setHeaderText("Select the receiving player");
        toDialog.setContentText("To player:");

        Optional<Player> toResult = toDialog.showAndWait();
        if (toResult.isEmpty()) return;

        Player toPlayer = toResult.get();

        ChoiceDialog<Property> propertyDialog = new ChoiceDialog<>();
        propertyDialog.getItems().addAll(fromPlayer.getOwnedProperties());
        propertyDialog.setTitle("Trade Property");
        propertyDialog.setHeaderText("Select a property to trade");
        propertyDialog.setContentText("Property:");

        Optional<Property> propertyResult = propertyDialog.showAndWait();
        if (propertyResult.isEmpty()) return;

        executeCommand(new TradePropertyCommand(model, fromPlayer, toPlayer, propertyResult.get()));
    }

    private void goBackToMenu() {
        MenuModel menuModel = new MenuModel();
        MenuView menuView = new MenuView();
        new MenuPresenter(menuModel, menuView, stage);

        stage.setTitle("Monopoly");
        stage.setScene(menuView.createScene());
        stage.show();
    }

    private void addLog(String message) {
        view.getLogArea().appendText(message + "\n");
    }


    private void offerBuyIfNeeded() {

        if (!(model.getTurnState() instanceof WaitingForBuyState)) {
            return;
        }

        Property property = model.getCurrentPlayerProperty();
        if (property == null) return;

        Player player = model.getCurrentPlayer();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText(player.getName() + " landed on " + property.getTile());
        alert.setContentText("Buy for $" + property.getPrice() + "?");

        ButtonType buy = new ButtonType("Buy");
        ButtonType skip = new ButtonType("Skip");

        alert.getButtonTypes().setAll(buy, skip);

        var result = alert.showAndWait();

        if (result.isPresent() && result.get() == buy) {
            executeCommand(new BuyPropertyCommand(model));
        } else {
            model.getTurnState().endTurn(model);
        }
    }

    private void saveGame() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Game");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Save Files", "*.dat")
        );
        fileChooser.setInitialFileName("monopoly-save.dat");

        File file = fileChooser.showSaveDialog(stage);

        if (file == null) {
            return;
        }

        try {
            saveGameService.save(model.getGame(), file);
            model.setLastMessage("Game saved successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            model.setLastMessage("Failed to save game.");
        }
    }

    private void loadGame() {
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
            model.setGame(saveGameService.load(file));
            model.setLastMessage("Game loaded successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            model.setLastMessage("Failed to load game.");
        }
    }

    @Override
    public void onGameChanged() {
        refreshAll();
    }
}
