package model;

import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.tuple.Triple;

import model.player.PlayerInfo;
import model.state.StateInfo;
import utils.enumerations.Color;
import utils.enumerations.ControlType;

/**
 * 
 * This interface contains some methods required to start the game.
 *
 */

public interface Model {
    /**
     * 
     * method whose aim is to set data structures when the game is started or
     * resumed.
     * 
     * @param playersInfo
     *            a list of information that includes the players names associated 
     *            with their {@link Color}, and with their {@link ControlType}.
     */
    void initGame(List<Triple<String, Color, ControlType>> playersInfo);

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
