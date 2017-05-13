package view.gamescreen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.jfoenix.controls.JFXButton;

import javafx.animation.FadeTransition;
import javafx.event.Event;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.transform.Scale;
import javafx.stage.Screen;
import javafx.util.Duration;
import view.ViewImpl;
import view.dialogs.TanksMovementDiag;
import view.gamescreen.listeners.GameStateButtonListener;
import view.gamescreen.listeners.StateListener;


/**
 * 
 * This class contains the code to display all states and continents on map.
 *
 */
public class WorldMap extends StackPane {

    private static final String DEFAULT_MAP = "/map/RiskClassicMap.txt";
    private static final double WIDTH = Screen.getPrimary().getBounds().getWidth() / 1.2;
    private static final double HEIGHT = Screen.getPrimary().getBounds().getHeight() / 1.2;

    private final TanksMovementDiag tanksMovDiag = new TanksMovementDiag();
    private final JFXButton gameStateBtn = new JFXButton("End deploy phase");

    private final List<State> viewStateList = new ArrayList<>();
    private final TankChooserSlider tankSlider = new TankChooserSlider(WIDTH / 8);

    private Optional<State> selectedCountry = Optional.empty();

    /**
     * 
     * Default class constructor.
     * 
     */
    public WorldMap() {
        this(DEFAULT_MAP);
    }
 
    /**
     * 
     * Class construction, it takes as input the map to load.
     * 
     * @param map
     *              Map relative path.
     *
     */
    public WorldMap(final String map) {
        final Group worldMapContainer = new Group();
        final Pane worldMap = new Pane();
        final BufferedReader statesPath = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream(map)));
        try {
            statesPath.lines().forEach(line -> {
                final State state = new State(line.split("!"));
                state.addEventHandler(javafx.scene.input.MouseEvent.MOUSE_CLICKED, (e -> {
                    setSelectedCountry(state);
                }));
                viewStateList.add(state);
                final TankIcon tankInfoImg = new TankIcon(state);
                worldMap.getChildren().add(0, state);
                worldMap.getChildren().add(tankInfoImg);
            });
        } finally {
            try {
                statesPath.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        worldMapContainer.getChildren().addAll(worldMap);

        worldMap.getTransforms().add(new Scale(WIDTH / worldMapContainer.getLayoutBounds().getWidth(), (HEIGHT) / worldMapContainer.getLayoutBounds().getHeight(), 0, 0));
        worldMapContainer.resize(WIDTH, HEIGHT);

        final HBox gameStateBtnContainer = new HBox();
        gameStateBtn.setOnMouseClicked(new GameStateButtonListener());
        gameStateBtnContainer.getChildren().add(gameStateBtn);
        gameStateBtnContainer.setAlignment(Pos.TOP_CENTER);

        addMoveTanksDiag(this);

        this.getChildren().addAll(tankSlider, gameStateBtnContainer, worldMapContainer);
        WorldMap.setAlignment(tankSlider, Pos.BOTTOM_CENTER);
        WorldMap.setAlignment(gameStateBtnContainer, Pos.TOP_CENTER);
    }

    private void resetStyle(final State country) {
        country.setId(null);
    }

    private void setSelectedCountry(final State country) {
        this.selectedCountry.ifPresent(o -> resetStyle(o));

        country.setId("selected");
        this.selectedCountry = Optional.of(country);
    }

    /**
     * 
     * Listener registerer for all state objects.
     * 
     * @param sidebar
     *                  GameView Sidebar component.
     * @param footer
     *                  GameView footer component.
     * 
     */
    public void registerStateListener(final PlayerInfoSidebar sidebar, final FooterInfoBox footer) {
        viewStateList.iterator().forEachRemaining(s -> s.addEventHandler(Event.ANY, new StateListener(sidebar, footer)));
    }

    /**
     * 
     * State list getter.
     * 
     * @return
     *          State list.
     * 
     */
    public List<State> getStatelist() {
        return this.viewStateList;
    }

    /**
     * 
     * It makes clickable only states owned by current active player.
     * 
     */
    public void enablesActivePlayerStates() {
        getStatelist().forEach(s -> {
            if (s.getOwner().equals(ViewImpl.getIstance().getPlayerList().getHead().getName())) {
                s.setDisable(false);
            }
        });
    }

    /**
     * 
     * This function disable (or enable) all states.
     * 
     * @param bool
     *              If true disables all states, otherwise it enables all.
     * 
     */
    public void toggleStates(final boolean bool) {
        getStatelist().forEach(s -> {
            s.setDisable(bool);
        });
    }
 
    /**
     * 
     * Print a text label on screen.
     * 
     * @param msg
     *              Text string to be print.
     * 
     */
    public void printMessageonScreen(final String msg) {
        final Label txt = new Label(msg);
        txt.setPrefWidth(WIDTH / 2);
        final FadeTransition anim = new FadeTransition(Duration.millis(1000), txt);
        anim.setFromValue(100);
        anim.setToValue(0);
        anim.setAutoReverse(true);
    }

    private void addMoveTanksDiag(final WorldMap container) {
        tanksMovDiag.setDialogContainer(container);
    }

    /**
     * 
     * It shows the dialog.
     * 
     */
    public void showMoveTanksDiag() {
        tanksMovDiag.show();
        tanksMovDiag.toFront();
    }

    /**
     * 
     * Slider getter.
     * 
     * @return
     *          tankChooser slider.
     * 
     */
    public TankChooserSlider getSlider() {
        return this.tankSlider;
    }

    /**
     * Button GameStateBtn getter.
     * 
     * @return
     *          GameStateBtn button.
     */
    public JFXButton getGameStateBtn() {
        return gameStateBtn;
    }

}
