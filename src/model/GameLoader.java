package model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Triple;

import model.player.Player;
import model.player.PlayerImpl;
import model.region.Region;
import model.region.RegionImpl;
import model.state.State;
import model.state.StateImpl;
import utils.CircularList;
import utils.CircularListImpl;
import utils.enumerations.Color;
import utils.enumerations.ControlType;
import utils.enumerations.MapType;

/**
 * Manages the initialization of the game. It permits to initialize a new game or to load one.
 * Its methods can be called only one time per game.
 */
public final class GameLoader {

    private static final int DEFINED_REGION_TO = 4;
    private static final int UNDEFINED_REGION_TO = 6;
    private boolean alreadyCalled = false;

    private static final GameLoader SINGLETON = new GameLoader();

    private GameLoader() { }

    /**
     * @return the singleton object.
     */
    public static GameLoader getGameLoader() {
        return SINGLETON;
    }

    /**
     * Initializes the game creating the basic structures for {@linkplain Model} work.
     * @param playersInfo
     *            a list of information that includes the players names associated 
     *            with their {@link Color}, and with their {@link ControlType}.
     * @param mapType
     *            the chosen map type.
     * @throws IOException
     *            when one of the initialization files not is found.
     * @return a {@link Model} already initialized.
     */
    public Model initGame(final List<Triple<String, Color, ControlType>> playersInfo, final MapType mapType) throws IOException {
        if (this.alreadyCalled) {
            throw new IllegalStateException("ERROR: IllegalStateException, game already initialized!");
        }
        this.alreadyCalled = true;

        Set<String> statesNames = new HashSet<>();
        Set<String> regionsNames = new HashSet<>();
        Map<String, List<String>> stateNeighbor = new HashMap<>();
        Map<String, String> stateRegion = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(GameLoader.class.getResourceAsStream(mapType.getStatesInitFile())))) {
            String line = reader.readLine();
            while (line != null) {
                String[] info = line.split(":");
                statesNames.add(info[0]);
                regionsNames.add(info[1]);
                stateRegion.put(info[0], info[1]);
                stateNeighbor.put(info[0], Arrays.asList(info[2].split("#")));
                line = reader.readLine();
            }
        }

        //Regions creation.
        Map<String, Integer> regionBonus = new HashMap<>();
        Set<Region> regionSet = new HashSet<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(GameLoader.class.getResourceAsStream(mapType.getRegionsInitFile())))) {
            regionBonus = reader.lines().map(l -> l.split(":")).collect(Collectors.toMap(e -> e[0], e -> Integer.parseInt(e[1])));
            for (String regionName : regionsNames) {
                regionSet.add(new RegionImpl(regionName, regionBonus.get(regionName)));
            }
        }

        //States creation.
        Set<State> statesSet = new TreeSet<>((State st1, State st2) -> {
                                                            Random rand = new Random();
                                                            return (st1.hashCode() - st2.hashCode()) + rand.nextInt();
                                                        });
        for (String state: statesNames) {
            String regionName = stateRegion.get(state);
            for (Region region : regionSet) {
                if (region.getName().equals(regionName)) {
                    State st = new StateImpl(state, region);
                    st.addTanks(1);
                    statesSet.add(st);
                    region.addAssociatedState(st);
                }
            }
        }
        this.addNeighborStates(statesSet, stateNeighbor);

        List<Set<Region>> info = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(GameLoader.class.getResourceAsStream(mapType.getAimManagerInitFile())))) {
             info = reader.lines().map(l -> l.split(":")).map(in -> {
                             Set<Region> tuple = new HashSet<>();
                             tuple.add(regionSet.stream().filter(e -> e.getName().equals(in[0])).findFirst().get());
                             tuple.add(regionSet.stream().filter(e -> e.getName().equals(in[1])).findFirst().get());
                             return tuple;
                             }).collect(Collectors.toCollection(ArrayList::new));
        }

        CircularList<Player> playersList = this.initializePlayerList(playersInfo);
        this.statesAssignement(playersList, statesSet);
        //Add a call to circularList for reset the initial head pointer (method not implemented yet).

        this.initializeManagers(info, mapType, playersList);
 
        return new ModelImpl(playersList, statesSet);
    }

//    public Model loadGame(File f) {
//       if (this.alreadyCalled) {
//          throw new IllegalStateException("ERROR: IllegalStateException, game already initialized!");
//       }
//       this.alreadyCalled=true;
//       return new ModelImpl();
//    }

    /**
     * Restores the flag to the initial state. This method can be called if a player decides 
     * to close the game but not the program.
     */
    public void gameClosed() {
        this.alreadyCalled = false;
    }

    private void initializeManagers(final List<Set<Region>> aimManagerInfo, final MapType mapType, final CircularList<Player> players) {
        AttackManager.getInstance().init(players);
        DeployManager.getInstance().init(players);
        AimManager.getInstance().init(aimManagerInfo.subList(0, DEFINED_REGION_TO), aimManagerInfo.subList(DEFINED_REGION_TO, UNDEFINED_REGION_TO), 
                mapType.getDefTargetNum(), mapType.getUndefTargetNum(), players);
    }

    private void addNeighborStates(final Set<State> stateSet, final Map<String, List<String>> stateNeighbor) {
        for (State state : stateSet) {
            List<String> neighborsName = stateNeighbor.entrySet().stream().filter(e -> e.getKey() == state.getName()).map(e -> e.getValue()).findFirst().get();
            Set<State> realNeighbors = stateSet.stream().filter(st -> neighborsName.contains(st.getName())).collect(Collectors.toSet());
            state.addNeighbouringState(realNeighbors);
        }
    }

    private CircularList<Player> initializePlayerList(final List<Triple<String, Color, ControlType>> playersInfo) {
        CircularList<Player> playersList = new CircularListImpl<>(new ArrayList<>());
        playersInfo.stream().forEach(e -> playersList.add(new PlayerImpl(e.getLeft(), e.getMiddle(), e.getRight(), 0)));
        Collections.shuffle(playersList);
        return playersList;
    }
 
    private void statesAssignement(final CircularList<Player> players, final Set<State> statesSet) {
        for (State state : statesSet) {
            players.getHead().addState(state);
            players.shift();
        }
    }
}
