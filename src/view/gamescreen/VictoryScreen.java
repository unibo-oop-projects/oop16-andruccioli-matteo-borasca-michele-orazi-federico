package view.gamescreen;

import com.jfoenix.controls.JFXButton;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import view.ViewImpl;
/**
 * 
 * This stage will be shown when a player win the game.
 * It will be set as stage in GameScreen Application.
 * @see GameScreen
 *
 */
public class VictoryScreen extends Stage {

    private static final String VICTORY_MSG = "Congratulations" + ViewImpl.getIstance().getPlayerList().getHead().getName() + "!";
    private static final double SPACING = 15;

    /**
     * 
     * Class constructor.
     * 
     */
    public VictoryScreen() {
        final Label victoryMsg = new Label(VICTORY_MSG);
        final BorderPane mainPane = new BorderPane(victoryMsg);
        final HBox buttonsContainer = new HBox(SPACING);
        final JFXButton toMainMenu = new JFXButton("To Main Menu");
        final JFXButton exit = new JFXButton("Exit");

        toMainMenu.setOnMouseClicked(e -> {
            ((Stage) ((JFXButton) e.getSource()).getScene().getWindow()).close();
            Platform.runLater(new Runnable() {
                public void run() {
                    new view.mainmenu.MainMenu().start(new Stage());
                }
            });
        });

        exit.setOnMouseClicked(e -> {
            Platform.exit();
            System.exit(0);
        });

        buttonsContainer.getChildren().addAll(toMainMenu, exit);
        mainPane.setBottom(buttonsContainer);
        this.setScene(new Scene(mainPane));
    }
}
