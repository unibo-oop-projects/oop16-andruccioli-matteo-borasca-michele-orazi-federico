package view.playersetup;

import java.util.stream.Collectors;

import org.omg.PortableServer.ServantRetentionPolicyValue;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXSnackbar;

import javafx.application.Application;
import javafx.collections.ListChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TreeItem;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
import utils.enumerations.Color;
import view.ViewImpl;

/**
 * 
 * PlayerSetup is a class containing start() method that start the player selection view.
 * This class includes all components of GUI, such as:
 * <ul>
 * <li>The HBox containing all nodes responsible of defining all player properties (name, color, type), 
 * <li>The players table in which are displayed all players that will actually play the game
 * <li>The StackPane containing map chooser and @see #startGame button
 * </ul>
 * <p>
 *  @see AddDataPanel
 *  @see PlayersTable
 */
public class PlayerSetup extends Application {

    private static final double WIDTH = 900;
    private static final double HEIGHT = 600;
    private static final double INSETS = 15.0;
    private static final double SPACING = 15.0;
    private static final long SNACKBAR_TIMEOUT = 1000;

    private static final String BATTLE_ICON_PATH = "/images/battle.png";
    private static final double BATTLE_ICON_SIZE = 32;
 
    private static final int MAX_N_PLAYERS = 6;
    private static final int MIN_N_PLAYERS = 3;

    private final BorderPane mainPane = new BorderPane();
    private final TreeItem<TempPlayer> root = new TreeItem<>(new TempPlayer("Players", null, false, null));
    private final PlayersTable playerView = new PlayersTable(root); 
    private final AddDataPanel addDataPane = new AddDataPanel(mainPane);
    private final JFXSnackbar snackBar = new JFXSnackbar(mainPane);
    private final JFXButton startGame = new JFXButton();
    private final JFXComboBox<Map> mapChooser = new JFXComboBox<>();

    @Override
    public void start(final Stage stage) {
        final Scene scene = new Scene(mainPane, PlayerSetup.WIDTH, PlayerSetup.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Risiko!!");
        scene.getStylesheets().add("/Style.css");

        /* Add 'addBtn' Button Listener */
        registerAddBtnListener();

        /* Add 'remove player' Listener */
        registerRemovePlayerListener();

        /* Footer Panel */
        final StackPane footerPanel = new StackPane();
        final HBox container = new HBox(SPACING);
        final ImageView startGameIcon = new ImageView(getClass().getResource(BATTLE_ICON_PATH).toExternalForm());
        mapChooser.getItems().add(Map.getClassicMap());

        startGameIcon.setFitHeight(BATTLE_ICON_SIZE);
        startGameIcon.setFitWidth(BATTLE_ICON_SIZE);
        startGame.setGraphic(startGameIcon);
        mapChooser.setPromptText("Select a map.");
        mapChooser.getStyleClass().add("combo-box");
        container.getChildren().addAll(mapChooser, startGame);
        footerPanel.getChildren().add(container);
        footerPanel.setAlignment(Pos.CENTER);
        container.setAlignment(Pos.CENTER);
        StackPane.setMargin(container, new Insets(INSETS));

        startGame.getStyleClass().add("startgame-button");

        /* Add 'startGame' Button Listener */
        registerStartBtnListener();

        /* Add nodes to main panel */
        mainPane.setTop(addDataPane);
        mainPane.setCenter(playerView);
        mainPane.setBottom(footerPanel);

        stage.setResizable(false);
        stage.show();
    }


    private void addTempPlayer(final String name, final Paint color, final Boolean isAI, final Color value) {
        root.getChildren().add(new TreeItem<>(new TempPlayer(name, color, isAI, value)));
        playerView.refresh();
    }

    private void registerAddBtnListener() {
        addDataPane.getAddBtn().setOnMouseClicked(e -> {
            if (!(addDataPane.getTextField().getText().isEmpty()) && addDataPane.getColorPicker().getColor().isPresent()) {
                if (root.getChildren().stream().anyMatch(p -> p.getValue().getName().equals(addDataPane.getTextField().getText()))) {
                    snackBar.show("Name already existing!", 1000);
                } else {
                    addTempPlayer(addDataPane.getTextField().getText(), addDataPane.getColorPicker().getColor().get(), addDataPane.getCheckBox().isSelected(), addDataPane.getColorPicker().getValue().get());
                    addDataPane.getColorPicker().getButtonList().stream().filter(bt -> bt.getBackground().getFills().get(0).getFill().equals(addDataPane.getColorPicker().getColor().get())).findAny().ifPresent(c -> {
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
            if (root.getChildren().size() < MIN_N_PLAYERS) {
                snackBar.show("Please insert " + MIN_N_PLAYERS +  " players!", SNACKBAR_TIMEOUT);
            } else {
                if (mapChooser.getValue() == null) {
                    mapChooser.setValue(Map.getClassicMap());
                }
                ViewImpl.getIstance().setGameMap(mapChooser.getValue());
                ViewImpl.getIstance().getController().initialization(root.getChildren().stream().filter(p -> p.isLeaf()).map(m -> m.getValue().toTriple()).collect(Collectors.toList()), mapChooser.getValue().getMapType());
                ((Stage) ((JFXButton) e.getSource()).getScene().getWindow()).close();
            }
        });
    }

    private void registerRemovePlayerListener() {
        root.getChildren().addListener((ListChangeListener<? super TreeItem<TempPlayer>>) c -> {
            while (c.next()) {
                if (c.wasRemoved()) {
                    addDataPane.getColorPicker().refreshButtonList(c.getRemoved().get(0).getValue().getColorValue());
                    addDataPane.getAddBtn().setDisable(false);
                }
            }
        });
    }
}
