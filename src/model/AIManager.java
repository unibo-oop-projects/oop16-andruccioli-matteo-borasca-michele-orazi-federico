package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.SerializationUtils;

import javafx.util.Pair;
import model.aim.DefinedConquerAim;
import model.aim.DestroyAim;
import model.aim.UndefinedConquerAim;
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
    private boolean attackPhaseEnded;
    private static final int MIN_EXTERNAL_TANKS = 3;
    private static final double ATTACK_RATIO = 3.0;
    private static final double DEFENSIVE_RATIO = 0.5;
    private static final int MINIMUM_TANK_NUM = 1;
    private static final int MAXIMUM_TANK_NUM = 3;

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
     * Method to initialize the AttackManager, must be called before using other
     * methods.
     * 
     * @param players
     *            The list of the players of the game.
     * @param states
     *            The list of all the states in this game.
     * @param regions
     *            The list of all the regions in this game.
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
        this.attackPhaseEnded = false;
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
        if (!this.initialized) {
            throw new IllegalStateException("AIManager not initialized yet.");
        }
        final Map<Pair<State, State>, Double> possibleAttacks = createBattleMap();
        final Pair<State, State> selectedKey = chooseFilter(possibleAttacks);
        if (selectedKey != null) {
            if (possibleAttacks.get(selectedKey) >= ATTACK_RATIO) {
                battleLoop(selectedKey);
            }

            if (AttackManager.getInstance().hasConquered()) {
                evaluateTankReplacement(selectedKey);
            }
        }
        this.attackPhaseEnded = true;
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
        this.updateGameboard();
        Optional<State> sourceState = Optional.empty();
        Optional<State> destinationState = Optional.empty();
        List<State> candidateStates = new ArrayList<>();
        int tanksToMove = 0;

        // Gets the internal States of the current player
        candidateStates = this.players.getHead().getStates().stream()
                .filter(state -> this.isInnerState(state) && state.getTanks() > 1).collect(Collectors.toList());
        if (candidateStates.isEmpty()) {
            // Gets the external States of the current player if there aren't
            // any internal States with at least 2 tanks.
            candidateStates = this.players.getHead().getStates().stream().filter(state -> !this.isInnerState(state))
                    .collect(Collectors.toList());
        }
        // Gets the State with the major number of tanks inside.
        sourceState = candidateStates.stream().max((s1, s2) -> Integer.compare(s1.getTanks(), s2.getTanks()));
        if (sourceState.isPresent()) {
            // Gets the non-internal neighboring State with the minor number of
            // tanks inside.
            destinationState = sourceState.get().getNeighbouringStates().stream()
                    .filter(state -> !this.isInnerState(state) && this.players.getHead().getStates().contains(state))
                    .min((s1, s2) -> Integer.compare(s1.getTanks(), s2.getTanks()));
            if (destinationState.isPresent()) {
                if (this.isInnerState(sourceState.get())) {
                    switch (sourceState.get().getTanks()) {
                    case 3:
                        tanksToMove = 2;
                        break;
                    case 2:
                        tanksToMove = 1;
                        break;
                    default:
                        tanksToMove = sourceState.get().getTanks() - 1;
                        break;
                    }
                } else if (!this.isInnerState(sourceState.get()) && sourceState.get().getTanks() > 3) {
                    tanksToMove = sourceState.get().getTanks() - MIN_EXTERNAL_TANKS;
                }
                if (tanksToMove != 0) {
                    DeployManager.getInstance().movementStateCheck(sourceState.get(), destinationState.get(),
                            tanksToMove);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Method that check if the AI player has finished to attack in that turn.
     * 
     * @return True if AI has finished to attack.
     * 
     */
    public boolean isAttackOver() {
        return attackPhaseEnded;
    }

    /**
     * Resets the manager to his initial state.
     */
    public void reset() {
        this.players = null;
        this.states = null;
        this.statesCopy = null;
        this.currentPlayerStates = null;
        this.regions = null;
        this.initialized = false;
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

    /**
     * this method selects those states available as attackers.
     * 
     * @return a list of selected states.
     * 
     */
    private List<State> getAvailableStates() {
        final List<State> available = new LinkedList<>(this.players.getHead().getStates());
        available.stream().filter(s -> isInnerState(s) || !containsMoreTanks(s)).forEach(s -> available.remove(s));
        return available;
    }

    private boolean containsMoreTanks(final State s) {
        return s.getTanks() > 1 ? true : false;
    }

    private Map<Pair<State, State>, Double> createBattleMap() {
        final Map<Pair<State, State>, Double> possibleAttacks = new HashMap<>();
        getAvailableStates()
                .forEach(s -> s.getNeighbouringStates().stream().filter(bs -> bs.getPlayer() != this.players.getHead())
                        .forEach(bs -> possibleAttacks.put(new Pair<State, State>(s, bs), (double) (getRatio(s, bs)))));
        return possibleAttacks;
    }

    private Pair<State, State> getBestPair(final Map<Pair<State, State>, Double> possibleAttacks) {
        Pair<State, State> selectedKey = null;
        double ratio = 0;
        for (final Pair<State, State> p : possibleAttacks.keySet()) {
            if (possibleAttacks.get(p) > ratio) {
                ratio = possibleAttacks.get(p);
                selectedKey = p;
            }
        }
        return selectedKey;
    }

    private Pair<State, State> getDestroyPair(final Map<Pair<State, State>, Double> possibleAttacks) {
        if (this.players.getHead().getAim() instanceof DestroyAim) {
            final Map<Pair<State, State>, Double> reduced = new HashMap<>(possibleAttacks);
            if (!((DestroyAim) this.players.getHead().getAim()).isSecondAimEnabled()) {
                reduced.keySet().stream()
                        .filter(p -> p.getValue().getPlayer()
                                .getColor() != ((DestroyAim) this.players.getHead().getAim()).getEnemy())
                        .forEach(p -> reduced.remove(p));
                if (!reduced.keySet().isEmpty()) {
                    final Pair<State, State> toRet = getBestPair(reduced);
                    if (reduced.get(toRet) >= ATTACK_RATIO) {
                        return toRet;
                    }
                }
            }
            return getBestPair(possibleAttacks);
        } else {
            throw new IllegalStateException("the player's aim isn't a DestroyAim");
        }
    }

    private Pair<State, State> getDefinedRegionPair(final Map<Pair<State, State>, Double> possibleAttacks) {
        if (this.players.getHead().getAim() instanceof DefinedConquerAim) {
            final Map<Pair<State, State>, Double> reduced = new HashMap<>(possibleAttacks);
            reduced.keySet().stream().filter(p -> !((DefinedConquerAim) this.players.getHead().getAim()).getRegionList()
                    .contains(p.getValue().getRegion())).forEach(p -> reduced.remove(p));
            if (!reduced.keySet().isEmpty()) {
                final Pair<State, State> toRet = getBestPair(reduced);
                if (reduced.get(toRet) >= ATTACK_RATIO) {
                    return toRet;
                }
            }
            return getBestPair(possibleAttacks);
        } else {
            throw new IllegalStateException("the player's aim isn't a DefinedConquerAim");
        }
    }

    private Pair<State, State> getUndefinedRegionPair(final Map<Pair<State, State>, Double> possibleAttacks) {
        if (this.players.getHead().getAim() instanceof UndefinedConquerAim) {
            final Map<Pair<State, State>, Double> reduced = new HashMap<>(possibleAttacks);
            final List<Region> toConquer = new LinkedList<>(
                    ((UndefinedConquerAim) this.players.getHead().getAim()).getRegionList());
            toConquer.add(getThirdRegion(((DefinedConquerAim) this.players.getHead().getAim()).getRegionList()));
            reduced.keySet().stream().filter(p -> !toConquer.contains(p.getValue().getRegion()))
                    .forEach(p -> reduced.remove(p));
            if (!reduced.keySet().isEmpty()) {
                final Pair<State, State> toRet = getBestPair(reduced);
                if (reduced.get(toRet) >= ATTACK_RATIO) {
                    return toRet;
                }
            }
            return getBestPair(possibleAttacks);
        } else {
            throw new IllegalStateException("the player's aim isn't a DefinedConquerAim");
        }
    }

    private Region getThirdRegion(final List<Region> alreadySelected) {
        final Map<Region, Integer> map = new HashMap<>();
        final Random random = new Random();
        int max = 0;
        Region toRet = null;
        this.regions.stream().filter(r -> !alreadySelected.contains(r)).forEach(r -> map.put(r, 0));
        this.players.getHead().getStates().stream().filter(s -> !alreadySelected.contains(s.getRegion()))
                .forEach(s -> map.replace(s.getRegion(), map.get(s.getRegion()) + 1));
        for (final Region r : map.keySet()) {
            if (map.get(r) > max) {
                max = map.get(r);
                toRet = r;
            }
        }
        if (toRet == null) {
            final List<Region> temp = new ArrayList<>();
            temp.removeAll(alreadySelected);
            toRet = temp.get(random.nextInt(temp.size()));
        }

        return toRet;

    }

    private Pair<State, State> chooseFilter(final Map<Pair<State, State>, Double> possibleAttacks) {
        if (this.players.getHead().getAim() instanceof DestroyAim) {
            return getDestroyPair(possibleAttacks);
        } else if (this.players.getHead().getAim() instanceof DefinedConquerAim) {
            return getDefinedRegionPair(possibleAttacks);
        } else if (this.players.getHead().getAim() instanceof UndefinedConquerAim) {
            return getUndefinedRegionPair(possibleAttacks);
        }

        return getBestPair(possibleAttacks);
    }

    private double getRatio(final State attacking, final State defending) {
        return (attacking.availableTanks() / defending.getTanks());
    }

    private int getMaximumAttackingTanks(final State attacking) {
        return attacking.availableTanks() < MAXIMUM_TANK_NUM ? attacking.availableTanks() : MAXIMUM_TANK_NUM;
    }

    private void battleLoop(final Pair<State, State> selectedKey) {
        do {
            AttackManager.getInstance().attackStateCheck(selectedKey.getKey(), selectedKey.getValue(),
                    getMaximumAttackingTanks(selectedKey.getKey()));
            AttackManager.getInstance().evaluateResults();
        } while (!AttackManager.getInstance().hasConquered()
                || getRatio(selectedKey.getKey(), selectedKey.getValue()) > DEFENSIVE_RATIO);
    }

    private void evaluateTankReplacement(final Pair<State, State> selectedKey) {
        if (!AttackManager.getInstance().hasConquered()) {
            throw new IllegalStateException("State attacked must have been conquered");
        }
        if (!isInnerState(selectedKey.getKey())) {
            AttackManager.getInstance().moveTanks(selectedKey.getKey().availableTanks());
        } else {
            if (selectedKey.getKey().availableTanks() > MAXIMUM_TANK_NUM) { 
                AttackManager.getInstance().moveTanks(fairlyDivide(selectedKey.getKey().getTanks()));
            }
        }
    }

    private int fairlyDivide(final int num) {
        if (num < MINIMUM_TANK_NUM) {
            throw new IllegalArgumentException("MAXIMUM_TANK_NUM is a lower bound for num");
        }
        return ((num - MAXIMUM_TANK_NUM) / 2);
    }

}
