import javafx.application.Application;
import javafx.stage.Stage;
import patterns.mvp.model.MenuModel;
import patterns.mvp.presenter.MenuPresenter;
import patterns.mvp.view.MenuView;


public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        MenuModel model = new MenuModel();
        MenuView view = new MenuView();
        new MenuPresenter(model, view, primaryStage);

        primaryStage.setTitle("Monopoly");
        primaryStage.setScene(view.createScene());
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}