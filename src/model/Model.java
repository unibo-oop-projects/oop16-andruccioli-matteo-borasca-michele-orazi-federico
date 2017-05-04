package model;

import java.util.List;
import java.util.Set;

import model.player.PlayerInfo;
import model.state.StateInfo;

/**
 * Interface for a Model. It manages the logic of the game.
 */

public interface Model {

    /**
     * orders the list of players.
     */
    void reorganize();

    /**
     * shifts all players left of one position in players' list.
     */
    void shiftPlayer();

    /**
     * @return the players' list
     */
    List<PlayerInfo> getPlayers();

    /**
     * @return a set of States
     */
    Set<StateInfo> getStates();

    /**
     * @return the singleton AttackManager
     */
    AttackManager getAttackManager();

    /**
     * @return the singleton AIManager
     */
    AIManager getAIManager();

    /**
     * @return the singleton DeployManager
     */
    DeployManager getDeployManager();

    /**
     * @return the player who is currently playing 
     */
    PlayerInfo getActualPlayer();

}
