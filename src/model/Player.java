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

    /**
     * Set number of tanks the player owns at the beginning of "initialization".
     * phase.
     * 
     * @param nTanks
     *          set n° of tanks the player owns when game starts
     */
    void setTotalTanksToDeploy(int nTanks);

}
