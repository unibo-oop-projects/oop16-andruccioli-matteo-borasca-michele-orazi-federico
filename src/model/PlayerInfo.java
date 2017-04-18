package model;

import java.util.Set;

/**
 * 
 * An interface that makes accessible the information of a Player.
 *
 */
public interface PlayerInfo {

    /**
     * @return The name of this Player.
     */
    String getName();

    /**
     * @return The Color associated to this Player.
     */
    Color getColor();

    /**
     * @return true if the player is controlled by AI, false otherwise.
     */
    boolean isAI();

    /**
     * @return a set of states occupied by the player
     */
    Set<State> getStates();

    /**
     * @return a set of regions occupied by the player
     */
    Set<Region> getRegions();

    /**
     * @return number of tanks still not deployed by the player during the
     *         "initialization" phase
     */
    int getTotalTanksToDeploy();
}
