package view.gamescreen;

import java.util.List;

import com.jfoenix.controls.JFXButton;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.TilePane;
import javafx.stage.Screen;
import view.ViewImpl;

/**
 * 
 * This class represent bottom row of gameScreen view. It contains:
 * <ul>
 * <li>Attacking state
 * <li>Attacking dice
 * <li>Battle confirmation button
 * <li>Attacking dice
 * <li>Defending state
 * </ul>
 */
public class FooterInfoBox extends HBox {

    private static final double WIDTH = Screen.getPrimary().getBounds().getWidth();
    private static final double HEIGHT = Screen.getPrimary().getBounds().getHeight() / 15;

    private static final String BATTLE_ICON_PATH = "/images/battle.png";

    private final Label atkStateName = new Label("");
    private final Label defStateName = new Label("");
    private static final TilePane ATK_DICE = new TilePane();
    private static final TilePane DEF_DICE = new TilePane();
    private final JFXButton battle = new JFXButton();

    /**
     * 
     * Class constructor.
     * 
     */
    public FooterInfoBox() {
        ATK_DICE.getChildren().addAll(new Dice(0), new Dice(0), new Dice(0));
        DEF_DICE.getChildren().addAll(new Dice(0), new Dice(0), new Dice(0));

        battle.setGraphic(new ImageView(getClass().getResource(BATTLE_ICON_PATH).toExternalForm()));

        atkStateName.setPrefSize(WIDTH / 3, HEIGHT);
        defStateName.setPrefSize(WIDTH / 3, HEIGHT);
        ATK_DICE.setPrefHeight(HEIGHT);
        ATK_DICE.setAlignment(Pos.CENTER);
        ATK_DICE.setHgap(10);
        DEF_DICE.setPrefHeight(HEIGHT);
        DEF_DICE.setAlignment(Pos.CENTER);
        DEF_DICE.setHgap(10);
        battle.setPrefSize(battle.getWidth(), HEIGHT);

        HBox.setHgrow(atkStateName, Priority.ALWAYS);
        HBox.setHgrow(ATK_DICE, Priority.ALWAYS);
        HBox.setHgrow(battle, Priority.ALWAYS);
        HBox.setHgrow(DEF_DICE, Priority.ALWAYS);
        HBox.setHgrow(defStateName, Priority.ALWAYS);

        this.getChildren().addAll(atkStateName, ATK_DICE, battle, DEF_DICE, defStateName);
    }

    /**
     * Attacker dice value updater.
     * 
     * @param valueList
     *                  List of dice values to display.
     * 
     */
    public static synchronized void updateAtkDice(final List<Integer> valueList) {
        Platform.runLater(() -> {
            ATK_DICE.getChildren().clear();
            valueList.iterator().forEachRemaining(v -> {
            ATK_DICE.getChildren().add(new Dice(v.intValue()));
            });
        });
    }

    /**
     * Defender dice value updater.
     * 
     * @param valueList
     *                  list of dice values to display.
     * 
     */
    public static synchronized void updateDefDice(final List<Integer> valueList) {
        Platform.runLater(() -> {
            DEF_DICE.getChildren().clear();
            valueList.iterator().forEachRemaining(v -> {
                DEF_DICE.getChildren().add(new Dice(v.intValue()));
            });
        });
    }

    /**
     * Update attacking player name.
     * 
     * @param name
     *              Actual name of the player.
     * 
     */
    public void updateAtkStateName(final String name) {
        this.atkStateName.setText(name);
    }

    /**
     * Update defending player name.
     * 
     * @param name
     *              Actual name of the player.
     * 
     */
    public void updateDefStateName(final String name) {
        this.defStateName.setText(name);
    }

    /**
     * 
     * Register battle button listener.
     * 
     * @param slider
     *              Slider from which take the tank number. //TEST
     * 
     */
    public void registerBattlebtnListenr(final TankChooserSlider slider) {
        battle.setOnMouseClicked(e -> {
            if (ViewImpl.getIstance().getAtkState().isPresent() && ViewImpl.getIstance().getDefState().isPresent()) {
                ViewImpl.getIstance().getController().checkStates(ViewImpl.getIstance().getAtkState().get(), ViewImpl.getIstance().getDefState().get(), slider.getValue());
            }
        });
    }
}
