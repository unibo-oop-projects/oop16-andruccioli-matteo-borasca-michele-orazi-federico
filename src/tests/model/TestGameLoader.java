package tests.model;

import org.junit.Test;
import static org.junit.Assert.assertTrue;

import model.GameLoader;
import model.Model;
import model.state.State;
import utils.enumerations.Color;
import utils.enumerations.ControlType;
import utils.enumerations.MapType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;

/**
 * A class for testing {@link model.GameLoader}.
 */
public final class TestGameLoader {

    private static final int ASIA_BONUS = 7;
    private static final int EUROPE_NAMERICAS_BONUS = 5;
    private static final int AFRICA_BONUS = 3;
    private static final int SAMERICA_OCEANIA_BONUS = 2;
    private List<Triple<String, Color, ControlType>> playersInfo = Arrays.asList(new ImmutableTriple<>("Tom Cruise", Color.RED, ControlType.HUMAN),
            new ImmutableTriple<>("Nicolas Cage", Color.YELLOW, ControlType.HUMAN),
            new ImmutableTriple<>("Scarlett Johansson", Color.PURPLE, ControlType.AI),
            new ImmutableTriple<>("Ian McKellen", Color.BLACK, ControlType.AI),
            new ImmutableTriple<>("Emma Watson", Color.RED, ControlType.HUMAN));;

    /**
     * Tests the performance of {@link model.GameLoader#initGame(List, MapType)} method and the correctness 
     * of {@link model.GameLoader#gameClosed()} method. 
     */
    @Test
    public void testPerformanceAndExceptionsLaunch() {
        GameLoader.getGameLoader().gameClosed();
        try {
            long time = System.currentTimeMillis();
            GameLoader.getGameLoader().initGame(this.playersInfo, MapType.ClassicMap);
            System.out.println("initGame() chronometer: " + (System.currentTimeMillis() - time) + "msec");
            GameLoader.getGameLoader().initGame(this.playersInfo, MapType.ClassicMap); //Throws the IllegalStateException.
            GameLoader.getGameLoader().gameClosed();
            GameLoader.getGameLoader().initGame(this.playersInfo, MapType.ClassicMap);
        } catch (IOException | IllegalStateException e) {
            System.out.println("Exception catched: " + e.getMessage());
        }
        GameLoader.getGameLoader().gameClosed();
        try {
            GameLoader.getGameLoader().initGame(null, MapType.ClassicMap);
        } catch (NullPointerException | IOException e) {
            System.out.println("Exception catched: " + e.getMessage());
        }
        GameLoader.getGameLoader().gameClosed();
        try {
            GameLoader.getGameLoader().initGame(this.playersInfo, null);
        } catch (NullPointerException | IOException e) {
            System.out.println("Exception catched: " + e.getMessage());
        }
    }

    /**
     * Tests the correctness of the creation of players list.
     */
    @Test
    public void testPlayersList() {
        Model model;
        try {
            model = GameLoader.getGameLoader().initGame(this.playersInfo, MapType.ClassicMap);
            List<String> playersNames = this.playersInfo.stream().map(e -> e.getLeft()).collect(Collectors.toList());
            List<Color> playersColors = this.playersInfo.stream().map(e -> e.getMiddle()).collect(Collectors.toList());
            List<ControlType> playersContrType = this.playersInfo.stream().map(e -> e.getRight()).collect(Collectors.toList());
            model.getPlayers().forEach(p -> assertTrue("Incorrect creation of players list", playersNames.contains(p.getName())));
            model.getPlayers().forEach(p -> assertTrue("Incorrect creation of players list", playersColors.contains(p.getColor())));
            model.getPlayers().forEach(p -> assertTrue("Incorrect creation of players list", playersContrType.contains(p.playerType())));
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        GameLoader.getGameLoader().gameClosed();
    }

    /**
     * Test the correctness of the creation of states and regions.
     */
    @Test
    public void testRegionsAndStates() {
        List<String> statesNames = new ArrayList<>();
        Set<String> regionsNames = new HashSet<>();
        Set<Integer> regionsBonus = new HashSet<>();
        Model model;
        try {
            model = GameLoader.getGameLoader().initGame(this.playersInfo, MapType.ClassicMap);
            statesNames.addAll(Arrays.asList("Japan", "India", "Middle east", "Afghanistan", "Ural", "Siberia",
                    "Yakutsk", "Kamchatka", "Mongolia", "Irkutsk", "China", "Siam", "Southern Europe", "Western Europe", "Northern Europe",
                    "Ukraine", "Scandinavia", "Great Britain", "Iceland", "New Guinea", "Western Australia", "Eastern Australia", "Indonesia", 
                    "Madagascar", "South Africa", "East Africa", "Congo", "North Africa", "Egypt", "Greenland", "Western United States", 
                    "Eastern United States", "Central America", "Quebec", "Alberta", "Northwest Territory", "Ontario", "Alaska", "Peru",
                    "Argentina", "Venezuela", "Brazil"));
            regionsNames.addAll(Arrays.asList("Asia", "North America", "Europe", "Africa", "South America", "Oceania"));
            regionsBonus.addAll(Arrays.asList(ASIA_BONUS, EUROPE_NAMERICAS_BONUS, AFRICA_BONUS, SAMERICA_OCEANIA_BONUS));
            model.getStates().forEach(s -> assertTrue("Incorrect creation of states list", statesNames.contains(s.getName())));
            model.getStates().forEach(s -> assertTrue("Incorrect creation of states list", s.getTanks() == 1));
            model.getStates().forEach(s -> assertTrue("Incorrect creation of regions list", regionsNames.contains(s.getRegion().getName())));
            model.getStates().forEach(s -> assertTrue("Incorrect creation of regions list", regionsBonus.contains(s.getRegion().getBonusTanks())));
        } catch (IOException e) {
            e.printStackTrace();
        }
        GameLoader.getGameLoader().gameClosed();
    }

    /**
     * Test the assignment of states to each player.
     */
    @Test
    public void testAssignmentStatesToPlayers() {
        Set<State> statesToCompare = new HashSet<>();
        Model model;
        try {
            model = GameLoader.getGameLoader().initGame(this.playersInfo, MapType.ClassicMap);
            model.getPlayers().stream().map(p -> p.getStates()).forEach(e -> statesToCompare.addAll(e));
            assertTrue("Incorret assignemtent of states to the players", statesToCompare.equals(model.getStates()));
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        GameLoader.getGameLoader().gameClosed();
    }

}
