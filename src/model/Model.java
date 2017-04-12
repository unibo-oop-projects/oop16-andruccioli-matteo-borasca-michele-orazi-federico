package model;

import java.util.List;
import java.util.Set;

/**
 * 
 * This interface contains some methods required to start the game.
 *
 */

public interface Model {

    /**
     * @return true if the player is controlled by AI, false otherwise.
     */
    boolean isAI();

    /**
     * 
     * method whose aim is to set data structures when the game is started or
     * resumed.
     * 
     * @param players
     *            a list of string with the players names.
     */
    void initGame(List<String> players);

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
    List<Player> getPlayers();

    /**
     * @return a set of States
     */
    Set<State> getStates();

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

}
