package view.mainmenu;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDialog;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;


/**
 * 
 * This class shows application's first menu. It build a non resizable 400x600 window.
 * Extends Application class.
 *
 */
public final class MainMenu extends Application {

    /* Setting up constants. */
    private static final double WIDTH = 400;
    private static final double HEIGHT = 600;
    private static final double SPACING = 23;

    @Override
    public void start(final Stage stage) throws IOException {
        final BorderPane mainPane = new BorderPane();
        final VBox buttonContainer = new VBox(MainMenu.SPACING);
        final Scene scene = new Scene(mainPane, MainMenu.WIDTH, MainMenu.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Risiko!!");
        scene.getStylesheets().add("/Style.css");

        /* Setting up buttons. */
        final JFXButton newGame = new JFXButton("New Game");
        newGame.getStyleClass().add("menu-button");
        newGame.setOnMouseClicked(e -> {System.out.println("Click!");});

        final JFXButton loadGame = new JFXButton("Load Game");
        loadGame.getStyleClass().add("menu-button");
        loadGame.setDisable(true);

        final JFXButton gameRules = new JFXButton("Game Rules");
        gameRules.getStyleClass().add("menu-button");
        gameRules.setOnMouseClicked(e -> {
            final JFXDialog gameRulesDiag = new JFXDialog();
            gameRulesDiag.show();
        });

        final JFXButton options = new JFXButton("Options");
        options.getStyleClass().add("menu-button");
        options.setOnMouseClicked(e -> {System.out.println("Click!");});

        final JFXButton exit = new JFXButton("Exit");
        exit.getStyleClass().add("menu-button");
        exit.setOnMouseClicked(e -> {
            final JFXDialog gameRulesDiag = new JFXDialog();
            gameRulesDiag.show();
        });

        /* Setting up Logo Image. */
        //StackPane logoContainer = new StackPane();
       SVGPath logo = new SVGPath();
       logo.getStyleClass().add("logo-image");
       logo.setContent(new BufferedReader(new InputStreamReader(this.getClass().getResourceAsStream("/images/tankLogo.txt"))).readLine());

        /* Completing Stage. */
        buttonContainer.getChildren().addAll(logo, newGame, loadGame, gameRules, options, exit);
        buttonContainer.setAlignment(Pos.CENTER);
        mainPane.setCenter(buttonContainer);
        /* Reset Focus. */
        mainPane.requestFocus();

        stage.setResizable(false);
        stage.show();
    }

//To Be Removed...
    public static void main(String[] args) {
        Application.launch(args);

    }

}
