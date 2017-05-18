package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.SerializationUtils;

import javafx.util.Pair;
import model.exceptions.GameOverException;
import model.player.Player;
import model.region.Region;
import model.state.State;
import model.state.StateInfo;
import utils.CircularList;

/**
 * 
 * Class used to make the AI players take moves.
 *
 */
public final class AIManager implements AIManagerInterface {

    private CircularList<Player> players;
    private Map<String, State> states;
    private Set<State> statesCopy;
    private Set<State> currentPlayerStates;
    private Set<Region> regions;
    private boolean initialized;

    private static class AIManagerHolder {
        private static final AIManager SINGLETON = new AIManager();
    }

    private AIManager() {
    }

    /**
     * 
     * @return The instance of the AIManager.
     * 
     */
    public static AIManager getInstance() {
        return AIManagerHolder.SINGLETON;
    }

    /**
     * Method to initialize the AttackManager, must be called before using other methods.
     * @param players
     *          The list of the players of the game.
     * @param states
     *          The list of all the states in this game.
     * @param regions
     *          The list of all the regions in this game.
     */
    public void init(final CircularList<Player> players, final Map<String, State> states, final Set<Region> regions) {
        if (this.initialized) {
            throw new IllegalStateException("AIManager yet initialized.");
        }
        this.players = players;
        this.states = states;
        this.statesCopy = new HashSet<>();
        for (final State s : this.states.values()) {
            this.statesCopy.add(SerializationUtils.clone(s));
        }
        this.currentPlayerStates = new HashSet<>();
        this.regions = regions;
        this.initialized = true;
    }

    /**
     * Method that deploy the tanks for AI players.
     * 
     * @throws GameOverException
     *             if the player has won the game.
     * 
     * @return The combination of State-Amount of tanks that player made.
     */
    public List<StateInfo> deployTanks() throws GameOverException {
        updateGameboard();
        final List<Pair<State, Integer>> choice = new ArrayList<>();
        final List<StateInfo> changedStates = new ArrayList<>();
        for (int i = 0; i < this.players.getHead().getTanksToDeploy(); i++) {
            State designedState = null;
            for (final State s : this.currentPlayerStates) {
                if (!isInnerState(s)) {
                    if (s.getTanks() == 1) {
                        designedState = s;
                        break;
                    }
                    if (designedState == null) {
                        designedState = s;
                    } else if (designedState.getTanks() > s.getTanks()) {
                        designedState = s;
                    }
                }
            }
            if (!choice.isEmpty()) {
                boolean added = false;
                Pair<State, Integer> temp = null;
                for (final Pair<State, Integer> p : choice) {
                    if (p.getKey().getName().equals(designedState.getName()) && !added) {
                        temp = p;
                        added = true;
                    }
                }
                if (added && temp != null) {
                    choice.add(new Pair<State, Integer>(temp.getKey(), temp.getValue() + 1));
                    designedState.addTanks(1);
                    choice.remove(temp);
                }
                if (!added) {
                    choice.add(new Pair<State, Integer>(states.get(designedState.getName()), 1));
                    designedState.addTanks(1);
                    changedStates.add(states.get(designedState.getName()));
                    added = true;
                }
            } else {
                choice.add(new Pair<State, Integer>(states.get(designedState.getName()), 1));
                designedState.addTanks(1);
                changedStates.add(states.get(designedState.getName()));
            }
        }
        try {
            DeployManager.getInstance().assignmentCheck(choice);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return changedStates;
    }

    /**
     * Method used for AI players to attack.
     * 
     * @throws GameOverException
     *             if the player has won the game.
     */
    public void attack() throws GameOverException {

    }

    /**
     * Method used for AI players to move tanks.
     * 
     * @throws GameOverException
     *             if the player has won the game.
     * 
     * @return True if a movement is done.
     */
    public boolean moveTanks() throws GameOverException {
        return false;
    }

    /**
     * Method that check if the AI player has finished to attack in that turn.
     * 
     * @return True if AI has finished to attack.
     * 
     */
    public boolean isAttackOver() {
        return false;
    }

    private boolean isInnerState(final State state) {
        boolean isInner = true;
        for (final State s : state.getNeighbouringStates()) {
            if (!s.getPlayer().equals(state.getPlayer())) {
                isInner = false;
                break;
            }
        }
        return isInner;
    }

    private void updateGameboard() {
        this.currentPlayerStates.clear();
        for (final State s : this.statesCopy) {
            if (s.getPlayer().getName().equals(this.players.getHead().getName())) {
                this.currentPlayerStates.add(s);
            }
        }
    }

}
