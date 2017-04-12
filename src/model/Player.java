package model;

import java.util.Set;

/**
 * 
 * The interface models the concept of Player in Risk, this interface offers
 * different methods to access the various fields of the class.
 *
 */

public interface Player {

    /**
     * @return The name of this Player.
     */
    String getName();

    /**
     * @return The Color associated to this Player.
     */
    Color getColor();

    /**
     * @return true if the player is controlled by a person, false if it's
     *         controlled by AI
     */
    boolean isHuman();

    /**
     * @return a set of states occupied by the player
     */
    Set<State> getStates();

    /**
     * @return a set of regions occupied by the player
     */
    Set<Region> getRegions();

    /**
     * @return number of tanks still undeployed by the player during the
     *         "initialization" phase
     */
    int getTotalTankToDeploy();

    /**
     * Set number of tanks the player owns at the beginning of "initialization".
     * phase
     */
    void setTotalTankToDeploy();

}
