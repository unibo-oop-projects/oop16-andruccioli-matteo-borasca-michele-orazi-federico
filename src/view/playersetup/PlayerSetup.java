package view.playersetup;

import java.util.stream.Collectors;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXSnackbar;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TreeItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
import utils.enumerations.Color;
import view.ViewImpl;

/**
 * 
 * This class is responsible of the creation of player list (on user interaction).
 *
 */
public class PlayerSetup extends Application {

    private static final double WIDTH = 900;
    private static final double HEIGHT = 600;
    private static final double INSETS = 25.0;
    private static final long SNACKBAR_TIMEOUT = 1000;

    private static final int MAX_N_PLAYERS = 6;

    private final TreeItem<TempPlayer> root = new TreeItem<>(new TempPlayer("Players", null, false, null));
    private final PlayersTable playerView = new PlayersTable(root); 
    private final BorderPane mainPane = new BorderPane();

    private final AddDataPanel addDataPane = new AddDataPanel(mainPane);
    private final JFXSnackbar snackBar = new JFXSnackbar(mainPane);
    private final JFXButton startGame = new JFXButton("Start!");

    @Override
    public void start(final Stage stage) {
        final Scene scene = new Scene(mainPane, PlayerSetup.WIDTH, PlayerSetup.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Risiko!!");
        scene.getStylesheets().add("/Style.css");

        /* Add 'addBtn' Button Listener */
        registerAddBtnListener();

        /* Start Button Panel */
        final StackPane startBtnContainer = new StackPane();
        startBtnContainer.setAlignment(Pos.CENTER);
        StackPane.setMargin(startGame, new Insets(INSETS));
        startBtnContainer.getChildren().add(startGame);
        registerStartBtnListener();
        startGame.getStyleClass().add("startgame-button");

        /* Add nodes to main panel */
        mainPane.setTop(addDataPane);
        mainPane.setCenter(playerView);
        mainPane.setBottom(startBtnContainer);

        stage.setResizable(false);
        stage.show();
    }

    private void registerAddBtnListener() {
        addDataPane.getAddBtn().setOnMouseClicked(e -> {
            if (!(addDataPane.getTextField().getText().isEmpty()) && addDataPane.getColorPicker().getColor().isPresent()) {
                if (root.getChildren().stream().anyMatch(p -> p.getValue().getName().equals(addDataPane.getTextField().getText()))) {
                    snackBar.show("Name already exixsting!", 1000);
                } else {
                    addTempPlayer(addDataPane.getTextField().getText(), addDataPane.getColorPicker().getColor().get(), addDataPane.getCheckBox().isSelected(), addDataPane.getColorPicker().getValue().get());
                    ColorPicker.getButtonList().stream().filter(bt -> bt.getBackground().getFills().get(0).getFill().equals(addDataPane.getColorPicker().getColor().get())).findAny().ifPresent(c -> {
                        c.setDisable(true);
                        addDataPane.getTextField().setText("");
                        addDataPane.getColorPicker().reset();
                        addDataPane.getCheckBox().setSelected(false);
                        });
                }
            } else {
                if (addDataPane.getTextField().getText().isEmpty()) {
                    snackBar.show("Please insert a valid name!", 1000);
                } else 
                if (!addDataPane.getColorPicker().getColor().isPresent()) {
                    snackBar.show("Please select a valid color!", 1000);
                }
            }
        if (root.getChildren().size() == (MAX_N_PLAYERS)) {
            addDataPane.getAddBtn().setDisable(true);
        }
    });
 }

    private void registerStartBtnListener() {
        startGame.setOnMouseClicked(e -> {
            if (root.getChildren().isEmpty()) {
                snackBar.show("Please insert one player!", SNACKBAR_TIMEOUT);
            } else {
                ViewImpl.getIstance().getController().initialization(root.getChildren().stream().filter(p -> p.isLeaf()).map(m -> m.getValue().toTriple()).collect(Collectors.toList()));
                Platform.runLater(new Runnable() {
                    public void run() {
                        new view.gamescreen.GameScreen().start(new Stage());
                    }
                });
                ((Stage) startGame.getScene().getWindow()).close();
            }
        });
    }

    private void addTempPlayer(final String name, final Paint color, final Boolean isAI, final Color value) {
        root.getChildren().add(new TreeItem<>(new TempPlayer(name, color, isAI, value)));
        playerView.refresh();
    }

  //To Be Removed...
    public static void main(String[] args) {
        Application.launch(args);

    }
}
