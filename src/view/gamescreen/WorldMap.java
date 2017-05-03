package view.gamescreen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.transform.Scale;
import javafx.stage.Screen;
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

    private final List<State> viewStateList = new ArrayList<>();

    private Optional<State> selectedCountry = Optional.empty();

    /**
     * 
     * Deafult class constructor.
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
        super();

        final Group worldMapContainer = new Group();
        final Pane worldMap = new Pane();
        final BufferedReader statesPath = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream(map)));
        try {
            statesPath.lines().forEach(line -> {
                final State state = new State(line.split("!"));
                state.addEventHandler(javafx.scene.input.MouseEvent.MOUSE_CLICKED, (e -> {
                    setSelectedCountry(state);
                    System.out.println("DC");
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
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        worldMapContainer.getChildren().add(worldMap);


        worldMap.getTransforms().add(new Scale(WIDTH / worldMapContainer.getLayoutBounds().getWidth(), (HEIGHT) / worldMapContainer.getLayoutBounds().getHeight(), 0, 0));
        worldMapContainer.resize(WIDTH, HEIGHT);

        this.getChildren().addAll(worldMapContainer);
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
     * Listener registerer for all state object.
     * 
     * @param sidebar
     *                  GameView Sidebar component.
     * @param footer
     *                  GameView footer component.
     * 
     */
    public void registerStateListener(final PlayerInfoSidebar sidebar, final FooterInfoBox footer) {
        viewStateList.iterator().forEachRemaining(s -> s.setOnMouseClicked(new StateListener(sidebar, footer)));
    }

}
