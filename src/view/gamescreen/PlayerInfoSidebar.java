package view.gamescreen;


import javafx.geometry.Orientation;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import view.gamescreen.events.InfoPlayerEvent;
import view.gamescreen.listeners.GameStateButtonListener;

/**
 * 
 * Sidebar pane that displays all info about player and about a state (when clicked).
 * It is composed of three parts, the first displays all player's info, the second displays
 * state info and the last shows all player's bonus card.
 *
 */
public class PlayerInfoSidebar extends StackPane {

    private static final double SIDEBAR_WIDTH = Screen.getPrimary().getBounds().getWidth() / 6;

    private final Label playerName = new Label("");
    private final Label playerAim = new Label("");
    private final Label playerStates = new Label("");
    private final Label stateName = new Label("");
    private final Label ownerName = new Label("");
    private final Label tanksNumber = new Label("");

    /**
     * 
     * Class constructor.
     * 
     */
    public PlayerInfoSidebar() {
        final VBox labelContainer = new VBox();

        final TilePane playerInfoContainer = new TilePane(Orientation.VERTICAL, 15, 15);
        playerInfoContainer.setPrefRows(3);
        playerInfoContainer.setMaxWidth(SIDEBAR_WIDTH);
        final Label name = new Label("Name: ");
        final Label target = new Label("Aim: ");
        final Label states = new Label("States: ");
        playerInfoContainer.getChildren().addAll(name, playerName, target, playerAim, states, playerStates);

        final TilePane stateInfoContainer = new TilePane(15, 15);
        stateInfoContainer.setPrefColumns(2);
        stateInfoContainer.setPrefRows(3);
        stateInfoContainer.setMaxWidth(SIDEBAR_WIDTH);
        final Label state = new Label("State: ");
        final Label owner = new Label("Owner: ");
        final Label tanks = new Label("Tanks: ");
        stateInfoContainer.getChildren().addAll(state, stateName, owner, ownerName, tanks, tanksNumber);

        final TilePane cardsContainer = new TilePane();

        labelContainer.getChildren().addAll(playerInfoContainer, stateInfoContainer, cardsContainer);
        this.getChildren().add(labelContainer);

        this.addEventHandler(InfoPlayerEvent.PLAYER_INFO_UPDATE, new GameStateButtonListener());
    }

    /**
     * 
     * Update player name text with a given name.
     * 
     * @param name
     *              Text to be added to the Label.
     * 
     */
    public void updatePlayerName(final String name) {
        playerName.setText(name);
    }

    /**
     * 
     * Update player aim text with a given string.
     * 
     * @param aim
     *              Text to be added to the Label.
     * 
     */
    public void updatePlayerTarget(final String aim) {
        playerAim.setText(aim);
    }

    /**
     * 
     * Update player states text with a given int.
     * 
     * @param states
     *              Text to be added to the Label.
     * 
     */
    public void updatePlayerStates(final int states) {
        playerStates.setText(String.valueOf(states));
    }

    /**
     * 
     * Update state name text with a given string.
     * 
     * @param state
     *              Text to be added to the Label.
     * 
     */
    public void updateStateName(final String state) {
        stateName.setText(state);
    }

    /**
     * 
     * Update state owner name text with a given string.
     * 
     * @param owner
     *              Text to be added to the Label.
     * 
     */
    public void updateOwnerName(final String owner) {
        ownerName.setText(owner);
    }

    /**
     * 
     * Update state tanks number with a given int.
     * 
     * @param tanks
     *              Text to be added to the Label.
     * 
     */
    public void updateTanksNumber(final int tanks) {
        tanksNumber.setText(String.valueOf(tanks));
    }

}
