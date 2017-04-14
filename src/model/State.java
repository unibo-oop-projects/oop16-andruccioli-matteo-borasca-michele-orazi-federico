package model;

import java.util.Set;

/**
 * 
 * The interface models what a geographical State is in Risk, this interface offers 
 * different methods to access the various fields of the class and methods to add, 
 * subtract and move tanks from one State to another.
 *
 */
public interface State {

    /**
     *@return The name of this State.
     */
    String getName();

    /**
     *@return The number of tanks on this State.
     */
    int getTanks();

    /**
     * @return The player owner of this State.
     */
    Player getPlayer();

    /**
     * Add a specified number of tanks on this State.
     * @param nTanks
     *           The number of tanks to add on this State.
     * 
     */
    void addTanks(int nTanks);

    /**
     * Method called after an attack has finished and some tanks of this State have been 
     * destroyed.
     * 
     * @param nTanks
     *           The number of tanks that have been destroyed.
     */
    void destroyTanks(int nTanks);

    /**
     * Method used to move a specified number of tanks from one State to another
     * of the same Player.
     * 
     * @param destination
     *            The destination state.
     * @param nTanks
     *            The number of tanks to move.
     */
    void moveTanks(State destination, int nTanks);


    /**
     * @return A set of the Neighbouring States.
     */
    Set<State> getNeighbouringStates();

    /**
     * @return the Region which contains the state.
     */
    Region getRegion();

    /**
     * 
     * @param state
     *          state which adjoins this one.
     * 
     */
    void addNeighbouringState(State state);

}
