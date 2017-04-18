package view.mainmenu;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


/**
 * 
 * This class shows application's first menu. It build a non resizable 400x600 window.
 * Extends Application class.
 *
 */
public final class MainMenu extends Application {

    /* Setting up contants. */
    private static final double WIDTH = 400;
    private static final double HEIGHT = 600;

    @Override
    public void start(final Stage stage) {
        final BorderPane mainPane = new BorderPane();
        final Scene scene = new Scene(mainPane, MainMenu.WIDTH, MainMenu.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Risiko!!");
        scene.getStylesheets().add("/Style.css");

        /*
         * 
         * TODO
         * 
         */

        stage.setResizable(false);
        stage.show();
    }

//To Be Removed...
    public static void main(String[] args) {
        // TODO Auto-generated method stub

    }

}
