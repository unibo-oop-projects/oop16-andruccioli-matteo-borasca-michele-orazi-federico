package view.playersetup;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 * 
 * This class is responsible of the creation of player list (on user interaction).
 *
 */
public class PlayerSetup extends Application {

    private static final double WIDTH = 1200;
    private static final double HEIGHT = 700;

    @Override
    public void start(final Stage stage) {
        final BorderPane mainPane = new BorderPane();
        final Scene scene = new Scene(mainPane, PlayerSetup.WIDTH, PlayerSetup.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Risiko!!");
        scene.getStylesheets().add("/Style.css");

        final HBox insertionRow = new HBox();



        mainPane.setTop(insertionRow);
        stage.setResizable(false);
        stage.show();
    }

  //To Be Removed...
    public static void main(String[] args) {
        Application.launch(args);

    }
}
