package view.gamescreen;

import java.util.List;

import com.jfoenix.controls.JFXButton;


import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.TilePane;
import javafx.stage.Screen;

/**
 * 
 * This class represent bottom row with info about:
 * Attacking/Defending state, attacking/defending dice and a button to start the battle.
 * 
 */
public class FooterInfoBox extends HBox {

    private static final double WIDTH = Screen.getPrimary().getBounds().getWidth();
    private static final double HEIGHT = Screen.getPrimary().getBounds().getHeight() / 15;

    private static final String BATTLE_ICON_PATH = "/images/battle.png";

    private final Label atkStateName = new Label("");
    private final Label defStateName = new Label("");
    private static final TilePane ATK_DICE = new TilePane();
    private static final TilePane DEF_DICE = new TilePane();
    private static final JFXButton BATTLE = new JFXButton();

    /**
     * 
     * Class constructor.
     * 
     */
    public FooterInfoBox() {
        ATK_DICE.getChildren().addAll(new Dice(0), new Dice(0), new Dice(0));
        DEF_DICE.getChildren().addAll(new Dice(0), new Dice(0), new Dice(0));

        BATTLE.setGraphic(new ImageView(getClass().getResource(BATTLE_ICON_PATH).toExternalForm()));

        atkStateName.setPrefSize(WIDTH / 3, HEIGHT);
        defStateName.setPrefSize(WIDTH / 3, HEIGHT);
        ATK_DICE.setPrefHeight(HEIGHT);
        ATK_DICE.setAlignment(Pos.CENTER);
        ATK_DICE.setHgap(10);
        DEF_DICE.setPrefHeight(HEIGHT);
        DEF_DICE.setAlignment(Pos.CENTER);
        DEF_DICE.setHgap(10);
        BATTLE.setPrefSize(BATTLE.getWidth(), HEIGHT);

        HBox.setHgrow(atkStateName, Priority.ALWAYS);
        HBox.setHgrow(ATK_DICE, Priority.ALWAYS);
        HBox.setHgrow(BATTLE, Priority.ALWAYS);
        HBox.setHgrow(DEF_DICE, Priority.ALWAYS);
        HBox.setHgrow(defStateName, Priority.ALWAYS);

        this.getChildren().addAll(atkStateName, ATK_DICE, BATTLE, DEF_DICE, defStateName);
    }

    /**
     * Attacker dice value updater.
     * 
     * @param valueList
     *                  List of dice values to display.
     * 
     */
    public static synchronized void updateAtkDice(final List<Integer> valueList) {
        ATK_DICE.getChildren().clear();
        valueList.iterator().forEachRemaining(v -> {
            ATK_DICE.getChildren().add(new Dice(v.intValue()));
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
        DEF_DICE.getChildren().clear();
        valueList.iterator().forEachRemaining(v -> {
            DEF_DICE.getChildren().add(new Dice(v.intValue()));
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
}
