package tests.model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

import javafx.util.Pair;
import model.AimManager;
import model.DeployManager;
import model.exceptions.GameOverException;
import model.player.Player;
import model.player.PlayerImpl;
import model.player.PlayerInfo;
import model.region.Region;
import model.region.RegionImpl;
import model.state.State;
import model.state.StateImpl;
import model.state.StateInfo;
import utils.CircularList;
import utils.CircularListImpl;
import utils.Log;
import utils.enumerations.Color;
import utils.enumerations.ControlType;
import view.View;

/**
 * A class for testing {@link model.DeployManager}.
 */
public class TestDeployManager {

    private static final int NUMBER_OF_TANKS_AFTER_DEPLOYMENT = 26;
    private static final int NUMBER_OF_TANKS_AFTER_MOVEMENT = 13;
    private static final int NUMBER_OF_TANKS_GERMANY = 21;
    private static final int NUMBER_OF_TANKS_SPAIN = 18;
    private static final int ITALY_INITIAL_TANKS = 6;
    private static final int SPAIN_INITIAL_TANKS = 5;
    private static final int DOUBLE_GARRISON_AIM = 5;
    private CircularList<Player> players;
    private Map<String, State> states;
    private Set<Region> regions;
    private final DeployManager dm = DeployManager.getInstance();
    private final AimManager aimMgr = AimManager.getInstance();
    private final Log log = Log.getLog();
    /**
     * 
     */
    @Test
    public void deployMgrTest() {
        createPlayers();
        init(new ArrayList<>(states.values()));
        while (!dm.isDeploymentPhaseFinished()) {
            dm.setTanksToDeploy();
            List<Pair<State, Integer>> choice1 = new ArrayList<>(
                    Arrays.asList(new Pair<State, Integer>(states.get("Italy"), states.get("Italy").getPlayer().getTanksToDeploy())));
            try {
                dm.assignmentCheck(choice1);
            } catch (IllegalArgumentException | GameOverException e) {
                e.printStackTrace();
            }
            choice1.clear();
            this.players.shift();
            dm.setTanksToDeploy();
            List<Pair<State, Integer>> choice2 = new ArrayList<>(
                    Arrays.asList(new Pair<State, Integer>(states.get("Germany"), states.get("Germany").getPlayer().getTanksToDeploy())));
            try {
                dm.assignmentCheck(choice2);
            } catch (IllegalArgumentException | GameOverException e) {
                e.printStackTrace();
            }
            choice2.clear();
            this.players.shift();
            dm.setTanksToDeploy();
            List<Pair<State, Integer>> choice3 = new ArrayList<>(
                    Arrays.asList(new Pair<State, Integer>(states.get("Cina"), states.get("Cina").getPlayer().getTanksToDeploy())));
            try {
                dm.assignmentCheck(choice3);
            } catch (IllegalArgumentException | GameOverException e) {
                e.printStackTrace();
            }
            choice3.clear();
            this.players.shift();
        }
        for (Player p : this.players) {
            assertEquals(p.getTanksToDeploy(), 0);
            assertEquals(p.getTotalTanksToDeploy(), 0);
        }
        assertEquals(states.get("Italy").getTanks(), NUMBER_OF_TANKS_AFTER_DEPLOYMENT);
        assertEquals(states.get("Germany").getTanks(), NUMBER_OF_TANKS_GERMANY);
        assertEquals(states.get("Cina").getTanks(), NUMBER_OF_TANKS_AFTER_DEPLOYMENT);

        try {
            dm.movementStateCheck(states.get("Italy"), states.get("Spain"), NUMBER_OF_TANKS_AFTER_MOVEMENT);
        } catch (IllegalArgumentException | GameOverException e) {
            e.printStackTrace();
        }
        assertEquals(states.get("Italy").getTanks(), NUMBER_OF_TANKS_AFTER_MOVEMENT);
        assertEquals(states.get("Spain").getTanks(), NUMBER_OF_TANKS_SPAIN);

    }

    private void createPlayers() {
        final int initialTanks = 20;
        final Set<Region> regions = new HashSet<>();
        final Region europe = new RegionImpl("Europe", 5);
        final Region asia = new RegionImpl("Asia", 7);
        regions.add(europe);
        regions.add(asia);
        this.regions = regions;
        final State italy = new StateImpl("Italy", europe);
        italy.addTanks(ITALY_INITIAL_TANKS);
        final State germany = new StateImpl("Germany", europe);
        germany.addTanks(1);
        final State spain = new StateImpl("Spain", europe);
        spain.addTanks(SPAIN_INITIAL_TANKS);

        final State cina = new StateImpl("Cina", asia);
        cina.addTanks(ITALY_INITIAL_TANKS);
        final State japan = new StateImpl("Japan", asia);
        japan.addTanks(1);

        final Set<State> italyNeighbours = new HashSet<>(Arrays.asList(germany, spain));
        final Set<State> germanyNeighbours = new HashSet<>(Arrays.asList(italy, spain, cina));
        final Set<State> spainNeighbours = new HashSet<>(Arrays.asList(italy, germany));
        final Set<State> cinaNeighbours = new HashSet<>(Arrays.asList(germany, japan));
        final Set<State> japanNeighbours = new HashSet<>(Arrays.asList(cina));
        italy.addNeighbouringState(italyNeighbours);
        germany.addNeighbouringState(germanyNeighbours);
        spain.addNeighbouringState(spainNeighbours);
        cina.addNeighbouringState(cinaNeighbours);
        japan.addNeighbouringState(japanNeighbours);
        final Map<String, State> states = new HashMap<>();
        states.put(italy.getName(), italy);
        states.put(germany.getName(), germany);
        states.put(spain.getName(), spain);
        states.put(cina.getName(), cina);
        states.put(japan.getName(), japan);
        assertEquals(italy, states.get("Italy"));
        final CircularList<Player> p = new CircularListImpl<>(Arrays.asList(
                new PlayerImpl("Michele", Color.BLACK, ControlType.HUMAN, initialTanks),
                new PlayerImpl("Oraz", Color.GREEN, ControlType.HUMAN, initialTanks),
                new PlayerImpl("Raffa", Color.RED, ControlType.HUMAN, initialTanks)
                ));
        p.getHead().addState(italy);
        italy.setPlayer(p.getHead());
        p.getHead().addState(spain);
        spain.setPlayer(p.getHead());
        p.getHead().addState(japan);
        japan.setPlayer(p.getHead());
        p.shift();
        p.getHead().addState(germany);
        germany.setPlayer(p.getHead());
        p.shift();
        p.getHead().addState(cina);
        cina.setPlayer(p.getHead());
        p.shift();
        this.players = p;
        this.states = states;
    }

    private void init(final List<State> states) {
        this.dm.init(this.players);
        final List<Set<Region>> defined = new ArrayList<>();
        defined.add(this.regions);
        final List<Set<Region>> undefined = new ArrayList<>();
        undefined.add(this.regions);
        this.aimMgr.init(defined, undefined, 3, DOUBLE_GARRISON_AIM, players);
        this.log.registerView(new View() {

            @Override
            public void updateStates() {
            }

            @Override
            public void updateLog(final String msg) {
            }

            @Override
            public void updateInfoPlayer() {
            }

            @Override
            public void updateDice(final List<Pair<Integer, Integer>> diceValue) {
            }

            @Override
            public void startView() {
            }

            @Override
            public void showVictory() {
            }

            @Override
            public void revertAction() {
            }

            @Override
            public void printError(final String error) {
            }

            @Override
            public void deployTanks() {
            }

            @Override
            public void deployPhaseFinished() {
            }

            @Override
            public void aIAttackPhaseFinished() {
            }

            @Override
            public void setGameList(final CircularList<? extends PlayerInfo> circularList, final Set<? extends StateInfo> set) {
            }

            @Override
            public void updateStates(final List<StateInfo> assignment) {
            }
        });
    }
}
