package view.gamescreen;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * 
 * Class representation of the main program's View. 
 *
 */
public class GameScreen extends Application {

    @Override
    public void start(final Stage stage) {
        final BorderPane mainPane = new BorderPane();
        final Scene scene = new Scene(mainPane);
        scene.getStylesheets().add("/Style.css");

        final WorldMap worldMap = new WorldMap();
        final Toolbar toolbar = new Toolbar();
        final FooterInfoBox footer = new FooterInfoBox();
        toolbar.registerComponents(worldMap);
        worldMap.registerStateListener(toolbar.getSideBar(), footer);

        mainPane.setCenter(worldMap);
        mainPane.setTop(toolbar);
        mainPane.setBottom(footer);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setFullScreen(true);
        stage.fullScreenExitKeyProperty().set(KeyCombination.NO_MATCH);
        stage.show();

        mainPane.requestFocus();
    }

    //To Be Removed
    public static void main(String[] args) {
        Application.launch(args);
    }

}
