package model;

/**
 * 
 * The interface models the concept of Player in Risk, this interface offers
 * different methods to access the various fields of the class.
 *
 */

public interface Player extends PlayerInfo {

    /**
     * Set number of tanks the player owns at the beginning of "initialization".
     * phase.
     * 
     * @param nTanks
     *          set n° of tanks the player owns when game starts
     */
    void setTotalTanksToDeploy(int nTanks);

}
