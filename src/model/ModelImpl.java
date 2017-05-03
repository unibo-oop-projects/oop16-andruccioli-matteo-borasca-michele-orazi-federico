package model;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import model.player.Player;
import model.player.PlayerInfo;
import model.state.State;
import model.state.StateInfo;
import utils.CircularList;

/**
 * Implementation of {@linkplain Model} interface.
 */
public class ModelImpl implements Model {

    private CircularList<Player> players;
    private Set<State> states;
    private Player actualPlayer;

    /**
     * Creates a ModelImpl object.
     * @param players
     *              the players list.
     * @param states
     *              the states set.
     */
    public ModelImpl(final CircularList<Player> players, final Set<State> states) {
        this.players = players;
        this.states = states;
        this.actualPlayer = this.players.getHead();
    }

    @Override
    public void reorganize() {

    }

    @Override
    public void shiftPlayer() {

    }

    @Override
    public List<PlayerInfo> getPlayers() {
        return this.players.stream().map(e -> (PlayerInfo) e).collect(Collectors.toList());
    }

    @Override
    public Set<StateInfo> getStates() {
        return this.states.stream().map(e -> (StateInfo) e).collect(Collectors.toSet());
    }

    @Override
    public AttackManager getAttackManager() {
        return AttackManager.getInstance();
    }

    @Override
    public AIManager getAIManager() {
        return AIManager.getInstance();
    }

    @Override
    public DeployManager getDeployManager() {
        return DeployManager.getInstance();
    }

    @Override
    public PlayerInfo getActualPlayer() {
        return this.actualPlayer;
    }

}
